package com.example.smart_campus.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.smart_campus.entity.Resource;
import com.example.smart_campus.repository.ResourceRepo;
import com.example.smart_campus.service.ResourceService;

@Service
public class ResourceServiceImpl implements ResourceService {

    @Autowired
    private ResourceRepo repo;

    @Override
    public Resource saveResource(Resource resource) {
        return repo.save(resource);
    }

    @Override
    public List<Resource> getAllResources() {
        return repo.findAll();
    }

    @Override
    public Resource getResourceById(Integer id) {
        return repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Resource Not Found"));
    }

    @Override
    public Resource updateResource(Integer id,
                                   Resource resource) {

        Resource existing =
                repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Resource Not Found"));

        existing.setResourceName(
                resource.getResourceName());

        existing.setType(resource.getType());
        existing.setRoom(resource.getRoom());

        return repo.save(existing);
    }

    @Override
    public void deleteResource(Integer id) {
        repo.deleteById(id);
    }
}