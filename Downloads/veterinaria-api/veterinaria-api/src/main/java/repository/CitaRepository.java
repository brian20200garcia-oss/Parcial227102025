package com.universidadcundinamarca.veterinaria.repository;

import com.universidadcundinamarca.veterinaria.model.Cita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query; // <-- Asegúrate de tener esta
import org.springframework.data.repository.query.Param; // <-- Asegúrate de tener esta
import org.springframework.stereotype.Repository;
import java.util.List; // <-- Asegúrate de tener esta

@Repository
public interface CitaRepository extends JpaRepository<Cita, Integer> {

    // CONSULTA 2: Citas pendientes de un veterinario a partir de la fecha y hora actual
    @Query(
            value = "SELECT c.* FROM cita c JOIN veterinario v ON c.id_veterinario = v.id_veterinario " +
                    "WHERE v.registro_profesional = :registroProfesional AND c.fecha_hora > NOW() AND c.estado = 'Programada' " +
                    "ORDER BY c.fecha_hora ASC",
            nativeQuery = true
    )
    List<Cita> findCitasPendientesByVeterinario(@Param("registroProfesional") String registroProfesional);

    // CONSULTA 4: Citas históricas de una mascota
    @Query(
            value = "SELECT c.fecha_hora, c.motivo, c.estado, v.nombre as nombre_veterinario " +
                    "FROM cita c JOIN veterinario v ON c.id_veterinario = v.id_veterinario " +
                    "WHERE c.id_mascota = :idMascota ORDER BY c.fecha_hora DESC",
            nativeQuery = true
    )
    List<Object[]> findCitasHistoricasByMascota(@Param("idMascota") Integer idMascota);
}