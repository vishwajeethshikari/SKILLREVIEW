package com.smartcity.service;

import com.smartcity.entity.ServiceEntity;
import com.smartcity.repository.ServiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceService {

    @Autowired
    private ServiceRepository repo;

    public ServiceEntity add(String name) {
        ServiceEntity s = new ServiceEntity();
        s.setName(name);
        s.setStatus("ACTIVE");
        return repo.save(s);
    }

    public List<ServiceEntity> getAll() {
        return repo.findAll();
    }

    public ServiceEntity toggle(Long id) {
        ServiceEntity s = repo.findById(id).orElseThrow();

        if (s.getStatus().equals("ACTIVE"))
            s.setStatus("INACTIVE");
        else
            s.setStatus("ACTIVE");

        return repo.save(s);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}