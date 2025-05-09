package com.f1.raceservice.dto;

import lombok.Data;

@Data
public class DriverDTO {
    private Long id;
    private String name;
    private String nationality;
    private int age;
    private String teamName;
}
