package com.helpaa.errand_api.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "genders")
public class Gender {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String gender;

    // getters & setters
}
