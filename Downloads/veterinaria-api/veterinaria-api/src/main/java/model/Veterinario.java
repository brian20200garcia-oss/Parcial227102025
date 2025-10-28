package com.universidadcundinamarca.veterinaria.model;

import jakarta.persistence.*;
import lombok.Data;
import java.io.Serializable;

@Entity
@Table(name = "veterinario")
@Data
public class Veterinario implements Serializable {

    @Id // PK
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_veterinario")
    private Integer idVeterinario;

    @Column(name = "nombre", length = 120, nullable = false) // VARCHAR(120)
    private String nombre;

    @Column(name = "especialidad", length = 100) // VARCHAR(100)
    private String especialidad;

    @Column(name = "registro_profesional", length = 60, unique = true, nullable = false) // UQ: VARCHAR(60)
    private String registroProfesional;
}
