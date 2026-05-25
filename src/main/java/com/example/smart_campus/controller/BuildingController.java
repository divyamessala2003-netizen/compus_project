package com.example.smart_campus.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.smart_campus.entity.Building;
import com.example.smart_campus.service.BuildingService;

@RestController
@RequestMapping("/api/building")
@CrossOrigin("*")
public class BuildingController {

    @Autowired
    private BuildingService service;

    @PostMapping("/save")
    public Building saveBuilding(@RequestBody Building building) {
        return service.saveBuilding(building);
    }

    @GetMapping("/all")
    public List<Building> getAllBuildings() {
        return service.getAllBuildings();
    }

    @GetMapping("/{id}")
    public Building getBuildingById(@PathVariable Integer id) {
        return service.getBuildingById(id);
    }

    @PutMapping("/update/{id}")
    public Building updateBuilding(
            @PathVariable Integer id,
            @RequestBody Building building) {

        return service.updateBuilding(id, building);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteBuilding(@PathVariable Integer id) {

        service.deleteBuilding(id);

        return "Building deleted successfully";
    }
}