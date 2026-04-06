package com.smartcity.controller;

import com.smartcity.entity.ServiceEntity;
import com.smartcity.service.ServiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/services")
@CrossOrigin("*")
public class ServiceController {

    @Autowired
    private ServiceService service;

    @PostMapping
    public ServiceEntity add(@RequestParam String name) {
        return service.add(name);
    }

    @GetMapping
    public List<ServiceEntity> getAll() {
        return service.getAll();
    }

    @PutMapping("/toggle/{id}")
    public ServiceEntity toggle(@PathVariable Long id) {
        return service.toggle(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}