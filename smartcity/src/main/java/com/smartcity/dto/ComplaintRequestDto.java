package com.smartcity.dto;

import lombok.Data;

@Data
public class ComplaintRequestDto {

    private String title;
    private String description;
    private String location;
    private String userEmail;
    private String status; // IMPORTANT
}