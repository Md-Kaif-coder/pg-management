package com.pgmanagement.service;

import com.pgmanagement.dto.AllocationRequest;
import com.pgmanagement.entity.Allocation;
import com.pgmanagement.entity.Bed;
import com.pgmanagement.entity.Tenant;
import com.pgmanagement.entity.User;
import com.pgmanagement.exception.ResourceNotFoundException;
import com.pgmanagement.exception.UnauthorizedException;
import com.pgmanagement.repository.AllocationRepository;
import com.pgmanagement.repository.BedRepository;
import com.pgmanagement.repository.TenantRepository;
import com.pgmanagement.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AllocationService {

    private final AllocationRepository allocationRepository;
    private final TenantRepository tenantRepository;
    private final BedRepository bedRepository;
    private final UserRepository userRepository;

    public AllocationService(
            AllocationRepository allocationRepository,
            TenantRepository tenantRepository,
            BedRepository bedRepository,
            UserRepository userRepository) {

        this.allocationRepository = allocationRepository;
        this.tenantRepository = tenantRepository;
        this.bedRepository = bedRepository;
        this.userRepository = userRepository;
    }

    public Allocation createAllocation(AllocationRequest request) {

        Tenant tenant = tenantRepository.findById(request.tenantId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Tenant not found with id: "
                                        + request.tenantId()));

        Bed bed = bedRepository.findById(request.bedId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Bed not found with id: "
                                        + request.bedId()));

        checkOwnership(bed);

        if (!"AVAILABLE".equalsIgnoreCase(bed.getStatus())) {
            throw new RuntimeException("Bed is not available");
        }

        Allocation allocation = new Allocation();

        allocation.setTenant(tenant);
        allocation.setBed(bed);
        allocation.setStartDate(request.startDate());
        allocation.setEndDate(request.endDate());
        allocation.setStatus(request.status());

        bed.setStatus("OCCUPIED");
        bedRepository.save(bed);

        return allocationRepository.save(allocation);
    }

    public List<Allocation> getAllAllocations() {
        return allocationRepository.findAll();
    }

    public Allocation checkout(Long id) {

        Allocation allocation = allocationRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Allocation not found with id: " + id));

        checkOwnership(allocation.getBed());

        allocation.setStatus("COMPLETED");

        Bed bed = allocation.getBed();
        bed.setStatus("AVAILABLE");

        bedRepository.save(bed);

        return allocationRepository.save(allocation);
    }

    private void checkOwnership(Bed bed) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        User currentUser = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        // ADMIN → everything allowed
        if ("ADMIN".equals(currentUser.getRole())) {
            return;
        }

        // OWNER → only own property's beds
        if (!bed.getRoom().getProperty().getOwner().getId()
                .equals(currentUser.getId())) {

            throw new UnauthorizedException(
                    "You are not authorized to manage this allocation");
        }
    }
}