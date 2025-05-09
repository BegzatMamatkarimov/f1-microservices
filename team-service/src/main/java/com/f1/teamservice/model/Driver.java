package com.f1.teamservice.model;

import lombok.Data;

@Data
public class Driver {
    private Long id;
    private String name;
    private String nationality;
    private int age;
    private String teamName;
}
