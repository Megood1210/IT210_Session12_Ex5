package com.session12.bai5.model;

import lombok.Data;

@Data
public class Doctor {
    private String id;
    private String name;
    private String specialty;
    private int experience;
    private String phone;
    private String address;
    private String joinDate;
    private String avatar;
}