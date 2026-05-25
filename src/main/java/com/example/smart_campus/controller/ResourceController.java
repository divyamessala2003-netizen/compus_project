package com.example.smart_campus.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.smart_campus.entity.Resource;
import com.example.smart_campus.service.ResourceService;

@RestController
@RequestMapping("/api/resource")
public class ResourceController {

    @Autowired
    private ResourceService service;

    @PostMapping("/save")
    public Resource saveResource(
            @RequestBody Resource resource) {

        return service.saveResource(resource);
    }

    @GetMapping("/all")
    public List<Resource> getAllResources() {

        return service.getAllResources();
    }

    @DeleteMapping("/{id}")
    public String deleteResource(
            @PathVariable Integer id) {

        service.deleteResource(id);

        return "Resource Deleted";
    }
}