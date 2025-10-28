package com.universidadcundinamarca.veterinaria.model;

import jakarta.persistence.*;
import lombok.Data;
import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name = "cita")
@Data
public class Cita implements Serializable {

    @Id // PK
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cita")
    private Integer idCita;

    @Temporal(TemporalType.TIMESTAMP) // TIMESTAMP
    @Column(name = "fecha_hora", nullable = false)
    private Date fechaHora;

    @Column(name = "motivo", length = 160) // VARCHAR(160)
    private String motivo;

    @Column(name = "estado", length = 20, nullable = false) // VARCHAR(20)
    private String estado;

    // FK a Mascota
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_mascota", nullable = false) // Columna de llave foránea
    private Mascota mascota;

    // FK a Veterinario
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_veterinario", nullable = false) // Columna de llave foránea
    private Veterinario veterinario;
}