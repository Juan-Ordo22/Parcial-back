package com.example.parcial.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Clinica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    private String direccion;

    private String telefono;
}

