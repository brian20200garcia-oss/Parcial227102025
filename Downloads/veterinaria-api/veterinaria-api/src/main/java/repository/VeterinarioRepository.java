package com.universidadcundinamarca.veterinaria.repository;

import com.universidadcundinamarca.veterinaria.model.Veterinario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query; // <-- Asegúrate de tener esta
import org.springframework.stereotype.Repository;
import java.util.List; // <-- Asegúrate de tener esta

@Repository
public interface VeterinarioRepository extends JpaRepository<Veterinario, Integer> {

    // CONSULTA 5: Veterinarios que más citas han atendido
    @Query(
            value = "SELECT v.nombre, COUNT(c.id_cita) as total_citas FROM veterinario v " +
                    "JOIN cita c ON v.id_veterinario = c.id_veterinario " +
                    "GROUP BY v.id_veterinario, v.nombre ORDER BY total_citas DESC",
            nativeQuery = true
    )
    List<Object[]> findTopVeterinariosByCitasAtendidas();
}