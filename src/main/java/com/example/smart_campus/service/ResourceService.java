package com.example.smart_campus.service;

import java.util.List;
import com.example.smart_campus.entity.Resource;

public interface ResourceService {

    Resource saveResource(Resource resource);

    List<Resource> getAllResources();

    Resource getResourceById(Integer id);

    Resource updateResource(Integer id, Resource resource);

    void deleteResource(Integer id);
}