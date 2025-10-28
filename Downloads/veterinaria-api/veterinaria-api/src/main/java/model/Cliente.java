package com.universidadcundinamarca.veterinaria.model;

import jakarta.persistence.*;
import lombok.Data;
import java.io.Serializable;

@Entity
@Table(name = "cliente")
@Data
public class Cliente implements Serializable {

    @Id // PK
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cliente")
    private Integer idCliente;

    @Column(name = "nombre", length = 120, nullable = false) // VARCHAR(120)
    private String nombre;

    @Column(name = "documento", length = 40, unique = true, nullable = false) // UQ: VARCHAR(40)
    private String documento;

    @Column(name = "telefono", length = 40) // VARCHAR(40)
    private String telefono;

    @Column(name = "correo", length = 120) // VARCHAR(120)
    private String correo;

    @Column(name = "direccion", length = 160) // VARCHAR(160)
    private String direccion;
}