package com.smartcity.dto;

import lombok.Data;

@Data
public class ComplaintResponseDto {
    private Long id;
    private String title;
    private String description;
    private String location;
    private String status;
}