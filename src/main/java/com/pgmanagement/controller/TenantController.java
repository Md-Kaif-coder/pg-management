package com.pgmanagement.controller;

import com.pgmanagement.dto.TenantRequest;
import com.pgmanagement.entity.Tenant;
import com.pgmanagement.service.TenantService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tenants")
public class TenantController {

    private final TenantService tenantService;

    public TenantController(TenantService tenantService) {
        this.tenantService = tenantService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Tenant createTenant(
            @Valid @RequestBody TenantRequest request) {

        return tenantService.createTenant(request);
    }

    @GetMapping
    public List<Tenant> getAllTenants() {
        return tenantService.getAllTenants();
    }

    @PutMapping("/{id}")
    public Tenant updateTenant(
            @PathVariable Long id,
            @Valid @RequestBody TenantRequest request) {

        return tenantService.updateTenant(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTenant(@PathVariable Long id) {
        tenantService.deleteTenant(id);
    }
}