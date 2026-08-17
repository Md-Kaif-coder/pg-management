package com.pgmanagement.controller;

import com.pgmanagement.dto.PropertyRequest;
import com.pgmanagement.entity.Property;
import com.pgmanagement.service.PropertyService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/properties")
public class PropertyController {

    private final PropertyService propertyService;

    public PropertyController(PropertyService propertyService) {
        this.propertyService = propertyService;
    }

    @GetMapping
    public List<Property> getAllProperties() {
        return propertyService.getAllProperties();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Property createProperty(@RequestBody PropertyRequest request) {
        return propertyService.createProperty(request);
    }

    @GetMapping("/search/city")
    public List<Property> searchByCity(@RequestParam String city) {
        return propertyService.searchByCity(city);
    }

    @GetMapping("/search/name")
    public List<Property> searchByName(@RequestParam String name) {
        return propertyService.searchByName(name);
    }


    @GetMapping("/{id}")
    public Property getPropertyById(@PathVariable Long id) {
        return propertyService.getPropertyById(id);
    }

    @PutMapping("/{id}")
    public Property updateProperty(
            @PathVariable Long id,
            @RequestBody PropertyRequest request) {

        return propertyService.updateProperty(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProperty(@PathVariable Long id) {
        propertyService.deleteProperty(id);
    }


    @GetMapping("/page")
    public Page<Property> getProperties(Pageable pageable) {
        return propertyService.getProperties(pageable);
    }


    @GetMapping("/search")
    public Page<Property> searchProperties(
            @RequestParam String city,
            @RequestParam String name,
            Pageable pageable) {

        return propertyService.searchProperties(city, name, pageable);
    }



}