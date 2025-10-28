package com.universidadcundinamarca.veterinaria.service;

import com.universidadcundinamarca.veterinaria.model.Cita;
import java.util.List;
import java.util.Optional;

public interface CitaService {
    List<Cita> findAll();
    Optional<Cita> findById(Integer id);
    Cita save(Cita cita);
    void deleteById(Integer id);

    // CONSULTA 2
    List<Cita> findCitasPendientesByVeterinario(String registroProfesional);

    // CONSULTA 4
    List<Object[]> findCitasHistoricasByMascota(Integer idMascota);
}