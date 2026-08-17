package com.pgmanagement.service;

import com.pgmanagement.dto.RoomRequest;
import com.pgmanagement.entity.Property;
import com.pgmanagement.entity.Room;
import com.pgmanagement.entity.User;
import com.pgmanagement.exception.ResourceNotFoundException;
import com.pgmanagement.exception.UnauthorizedException;
import com.pgmanagement.repository.PropertyRepository;
import com.pgmanagement.repository.RoomRepository;
import com.pgmanagement.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomService {

    private final RoomRepository roomRepository;
    private final PropertyRepository propertyRepository;
    private final UserRepository userRepository;

    public RoomService(
            RoomRepository roomRepository,
            PropertyRepository propertyRepository,
            UserRepository userRepository) {

        this.roomRepository = roomRepository;
        this.propertyRepository = propertyRepository;
        this.userRepository = userRepository;
    }

    public Room createRoom(RoomRequest request) {

        Property property = propertyRepository.findById(request.propertyId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Property not found with id: " + request.propertyId()));

        checkOwnership(property);

        Room room = new Room();

        room.setRoomNumber(request.roomNumber());
        room.setCapacity(request.capacity());
        room.setRent(request.rent());
        room.setStatus(request.status());
        room.setProperty(property);

        return roomRepository.save(room);
    }

    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    public Room updateRoom(Long id, RoomRequest request) {

        Room room = roomRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Room not found with id: " + id));

        checkOwnership(room.getProperty());

        Property property = propertyRepository.findById(request.propertyId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Property not found with id: "
                                        + request.propertyId()));

        checkOwnership(property);

        room.setRoomNumber(request.roomNumber());
        room.setCapacity(request.capacity());
        room.setRent(request.rent());
        room.setStatus(request.status());
        room.setProperty(property);

        return roomRepository.save(room);
    }

    public void deleteRoom(Long id) {

        Room room = roomRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Room not found with id: " + id));

        checkOwnership(room.getProperty());

        roomRepository.delete(room);
    }

    private void checkOwnership(Property property) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        User currentUser = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        if ("ADMIN".equals(currentUser.getRole())) {
            return;
        }

        if (!property.getOwner().getId().equals(currentUser.getId())) {
            throw new UnauthorizedException(
                    "You are not authorized to manage this room");
        }
    }
}