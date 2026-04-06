package com.smartcity.controller;

import com.smartcity.dto.*;
import com.smartcity.service.ComplaintService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/complaints")
public class ComplaintController {

    @Autowired
    private ComplaintService service;

    @PostMapping
    public ComplaintResponseDto add(@RequestBody ComplaintRequestDto dto) {
        return service.add(dto);
    }

    @GetMapping
    public List<ComplaintResponseDto> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public ComplaintResponseDto update(@PathVariable Long id,
                                       @RequestBody ComplaintRequestDto dto) {
        return service.update(id, dto.getStatus());
    }
}