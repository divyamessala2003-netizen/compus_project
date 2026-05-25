package com.example.smart_campus.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.smart_campus.entity.Building;
import com.example.smart_campus.repository.BuildingRepo;
import com.example.smart_campus.service.BuildingService;

@Service
public class BuildingServiceImpl implements BuildingService {

    @Autowired
    private BuildingRepo repo;

    @Override
    public Building saveBuilding(Building building) {
        return repo.save(building);
    }

    @Override
    public List<Building> getAllBuildings() {
        return repo.findAll();
    }

    @Override
    public Building getBuildingById(Integer id) {
        return repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Building Not Found"));
    }

    @Override
    public Building updateBuilding(Integer id, Building building) {

        Building existing = repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Building Not Found"));

        existing.setName(building.getName());
        existing.setLocation(building.getLocation());

        return repo.save(existing);
    }

    @Override
    public void deleteBuilding(Integer id) {
        repo.deleteById(id);
    }
}