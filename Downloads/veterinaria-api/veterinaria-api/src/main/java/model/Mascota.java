package com.universidadcundinamarca.veterinaria.model;

import jakarta.persistence.*;
import lombok.Data;
import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name = "mascota")
@Data
public class Mascota implements Serializable {

    @Id // PK
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_mascota")
    private Integer idMascota;

    @Column(name = "nombre", length = 80, nullable = false) // VARCHAR(80)
    private String nombre;

    @Column(name = "especie", length = 40) // VARCHAR(40)
    private String especie;

    @Column(name = "raza", length = 80) // VARCHAR(80)
    private String raza;

    @Column(name = "sexo", length = 10) // VARCHAR(10)
    private String sexo;

    @Temporal(TemporalType.DATE) // DATE
    @Column(name = "fecha_nac")
    private Date fechaNac;

    // Relación Many-to-One con Cliente (FK: id_cliente)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cliente", nullable = false) // Columna de llave foránea
    private Cliente cliente;
}