package com.pgmanagement.controller;

import com.pgmanagement.dto.AllocationRequest;
import com.pgmanagement.entity.Allocation;
import com.pgmanagement.service.AllocationService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/allocations")
public class AllocationController {

    private final AllocationService allocationService;

    public AllocationController(AllocationService allocationService) {
        this.allocationService = allocationService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Allocation createAllocation(
            @RequestBody AllocationRequest request) {

        return allocationService.createAllocation(request);
    }

    @GetMapping
    public List<Allocation> getAllAllocations() {
        return allocationService.getAllAllocations();
    }


    @PutMapping("/{id}/checkout")
    public Allocation checkout(@PathVariable Long id) {
        return allocationService.checkout(id);
    }

}