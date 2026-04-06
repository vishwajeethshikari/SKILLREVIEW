package com.smartcity.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class ServiceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String status; // ACTIVE / INACTIVE
}