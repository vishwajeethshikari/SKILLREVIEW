package com.smartcity.service;

import com.smartcity.dto.*;
import com.smartcity.entity.Complaint;
import com.smartcity.exception.ResourceNotFoundException;
import com.smartcity.repository.ComplaintRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ComplaintService {

    @Autowired
    private ComplaintRepository repo;

    @Autowired
    private ModelMapper mapper;

    public ComplaintResponseDto add(ComplaintRequestDto dto) {

        Complaint c = mapper.map(dto, Complaint.class);
        c.setStatus("PENDING");

        return mapper.map(repo.save(c), ComplaintResponseDto.class);
    }

    public List<ComplaintResponseDto> getAll() {

        return repo.findAll()
                .stream()
                .map(c -> mapper.map(c, ComplaintResponseDto.class))
                .collect(Collectors.toList());
    }

    public ComplaintResponseDto update(Long id, String status) {

        Complaint c = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Complaint not found"));

        c.setStatus(status);

        return mapper.map(repo.save(c), ComplaintResponseDto.class);
    }
}