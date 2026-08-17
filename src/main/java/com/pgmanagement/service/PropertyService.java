package com.pgmanagement.service;

import com.pgmanagement.dto.PropertyRequest;
import com.pgmanagement.entity.Property;
import com.pgmanagement.entity.User;
import com.pgmanagement.exception.ResourceNotFoundException;
import com.pgmanagement.exception.UnauthorizedException;
import com.pgmanagement.repository.PropertyRepository;
import com.pgmanagement.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PropertyService {

    private final PropertyRepository propertyRepository;
    private final UserRepository userRepository;

    public PropertyService(
            PropertyRepository propertyRepository,
            UserRepository userRepository) {

        this.propertyRepository = propertyRepository;
        this.userRepository = userRepository;
    }

    public List<Property> getAllProperties() {
        return propertyRepository.findAll();
    }

    public Property createProperty(PropertyRequest request) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        User owner = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with email: " + email));

        Property property = new Property();

        property.setName(request.name());
        property.setAddress(request.address());
        property.setCity(request.city());
        property.setDescription(request.description());
        property.setStatus(request.status());
        property.setOwner(owner);

        return propertyRepository.save(property);
    }

    public Property getPropertyById(Long id) {

        return propertyRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Property not found with id: " + id));
    }

    public Property updateProperty(Long id, PropertyRequest request) {

        Property property = getPropertyById(id);

        checkOwnership(property);

        property.setName(request.name());
        property.setAddress(request.address());
        property.setCity(request.city());
        property.setDescription(request.description());
        property.setStatus(request.status());

        return propertyRepository.save(property);
    }

    public void deleteProperty(Long id) {

        Property property = getPropertyById(id);

        checkOwnership(property);

        propertyRepository.delete(property);
    }


    public List<Property> searchByCity(String city) {
        return propertyRepository.findByCityIgnoreCase(city);
    }

    public List<Property> searchByName(String name) {
        return propertyRepository.findByNameContainingIgnoreCase(name);
    }


    public Page<Property> getProperties(Pageable pageable) {
        return propertyRepository.findAll(pageable);
    }


    public Page<Property> searchProperties(
            String city,
            String name,
            Pageable pageable) {

        return propertyRepository.searchProperties(city, name, pageable);
    }


    private void checkOwnership(Property property) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        User currentUser = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found"));

        // ADMIN can manage everything
        if ("ADMIN".equals(currentUser.getRole())) {
            return;
        }

        // OWNER can manage only own property
        if (!property.getOwner().getId().equals(currentUser.getId())) {
            throw new UnauthorizedException(
                    "You are not authorized to manage this property");
        }
    }
}