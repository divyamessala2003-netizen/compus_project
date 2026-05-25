package com.example.smart_campus.service;

import java.util.List;
import com.example.smart_campus.entity.Building;

public interface BuildingService {

    Building saveBuilding(Building building);

    List<Building> getAllBuildings();

    Building getBuildingById(Integer id);

    Building updateBuilding(Integer id, Building building);

    void deleteBuilding(Integer id);
}