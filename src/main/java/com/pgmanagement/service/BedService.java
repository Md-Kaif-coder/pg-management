package com.pgmanagement.service;

import com.pgmanagement.dto.BedRequest;
import com.pgmanagement.entity.Bed;
import com.pgmanagement.entity.Room;
import com.pgmanagement.entity.User;
import com.pgmanagement.exception.ResourceNotFoundException;
import com.pgmanagement.exception.UnauthorizedException;
import com.pgmanagement.repository.BedRepository;
import com.pgmanagement.repository.RoomRepository;
import com.pgmanagement.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BedService {

    private final BedRepository bedRepository;
    private final RoomRepository roomRepository;
    private final UserRepository userRepository;

    public BedService(
            BedRepository bedRepository,
            RoomRepository roomRepository,
            UserRepository userRepository) {

        this.bedRepository = bedRepository;
        this.roomRepository = roomRepository;
        this.userRepository = userRepository;
    }

    public Bed createBed(BedRequest request) {

        Room room = roomRepository.findById(request.roomId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Room not found with id: " + request.roomId()));

        checkOwnership(room);

        Bed bed = new Bed();

        bed.setBedNumber(request.bedNumber());
        bed.setRent(request.rent());
        bed.setStatus(request.status());
        bed.setRoom(room);

        return bedRepository.save(bed);
    }

    public List<Bed> getAllBeds() {
        return bedRepository.findAll();
    }

    public Bed updateBed(Long id, BedRequest request) {

        Bed bed = bedRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Bed not found with id: " + id));

        checkOwnership(bed.getRoom());

        Room room = roomRepository.findById(request.roomId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Room not found with id: " + request.roomId()));

        checkOwnership(room);

        bed.setBedNumber(request.bedNumber());
        bed.setRent(request.rent());
        bed.setStatus(request.status());
        bed.setRoom(room);

        return bedRepository.save(bed);
    }

    public void deleteBed(Long id) {

        Bed bed = bedRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Bed not found with id: " + id));

        checkOwnership(bed.getRoom());

        bedRepository.delete(bed);
    }

    private void checkOwnership(Room room) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        User currentUser = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        if ("ADMIN".equals(currentUser.getRole())) {
            return;
        }

        if (!room.getProperty().getOwner().getId()
                .equals(currentUser.getId())) {

            throw new UnauthorizedException(
                    "You are not authorized to manage this bed");
        }
    }
}