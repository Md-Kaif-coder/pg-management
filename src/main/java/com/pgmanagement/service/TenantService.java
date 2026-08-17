package com.pgmanagement.service;

import com.pgmanagement.dto.TenantRequest;
import com.pgmanagement.entity.Tenant;
import com.pgmanagement.exception.ResourceNotFoundException;
import com.pgmanagement.repository.TenantRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TenantService {

    private final TenantRepository tenantRepository;

    public TenantService(TenantRepository tenantRepository) {
        this.tenantRepository = tenantRepository;
    }

    public Tenant createTenant(TenantRequest request) {

        Tenant tenant = new Tenant();

        tenant.setName(request.name());
        tenant.setEmail(request.email());
        tenant.setPhone(request.phone());
        tenant.setAddress(request.address());
        tenant.setEmergencyContact(request.emergencyContact());
        tenant.setStatus(request.status());

        return tenantRepository.save(tenant);
    }

    public List<Tenant> getAllTenants() {
        return tenantRepository.findAll();
    }

    public Tenant updateTenant(Long id, TenantRequest request) {

        Tenant tenant = tenantRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Tenant not found with id: " + id));

        tenant.setName(request.name());
        tenant.setEmail(request.email());
        tenant.setPhone(request.phone());
        tenant.setAddress(request.address());
        tenant.setEmergencyContact(request.emergencyContact());
        tenant.setStatus(request.status());

        return tenantRepository.save(tenant);
    }

    public void deleteTenant(Long id) {

        Tenant tenant = tenantRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Tenant not found with id: " + id));

        tenantRepository.delete(tenant);
    }
}