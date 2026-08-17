package com.pgmanagement.controller;

import com.pgmanagement.dto.BedRequest;
import com.pgmanagement.entity.Bed;
import com.pgmanagement.service.BedService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/beds")
public class BedController {

    private final BedService bedService;

    public BedController(BedService bedService) {
        this.bedService = bedService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Bed createBed(@RequestBody BedRequest request) {
        return bedService.createBed(request);
    }

    @GetMapping
    public List<Bed> getAllBeds() {
        return bedService.getAllBeds();
    }

    @PutMapping("/{id}")
    public Bed updateBed(
            @PathVariable Long id,
            @RequestBody BedRequest request) {

        return bedService.updateBed(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteBed(@PathVariable Long id) {
        bedService.deleteBed(id);
    }
}