package com.universidadcundinamarca.veterinaria.service.impl;

import com.universidadcundinamarca.veterinaria.model.Cita;
import com.universidadcundinamarca.veterinaria.repository.CitaRepository;
import com.universidadcundinamarca.veterinaria.service.CitaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CitaServiceImpl implements CitaService {

    @Autowired
    private CitaRepository citaRepository;

    @Override
    public List<Cita> findAll() {
        return citaRepository.findAll();
    }

    @Override
    public Optional<Cita> findById(Integer id) {
        return citaRepository.findById(id);
    }

    @Override
    public Cita save(Cita cita) {
        // Validación de FK: La cita debe tener mascota y veterinario.
        if (cita.getMascota() == null || cita.getMascota().getIdMascota() == null) {
            throw new IllegalArgumentException("La cita debe tener una mascota asignada.");
        }
        if (cita.getVeterinario() == null || cita.getVeterinario().getIdVeterinario() == null) {
            throw new IllegalArgumentException("La cita debe tener un veterinario asignado.");
        }

        // Regla de negocio: Establecer un estado por defecto si es nueva
        if (cita.getEstado() == null || cita.getEstado().isEmpty()) {
            cita.setEstado("Programada");
        }
        return citaRepository.save(cita);
    }

    @Override
    public void deleteById(Integer id) {
        citaRepository.deleteById(id);
    }

    // CONSULTA 2: Implementación de la consulta nativa
    @Override
    public List<Cita> findCitasPendientesByVeterinario(String registroProfesional) {
        return citaRepository.findCitasPendientesByVeterinario(registroProfesional);
    }

    // CONSULTA 4: Implementación de la consulta nativa
    @Override
    public List<Object[]> findCitasHistoricasByMascota(Integer idMascota) {
        return citaRepository.findCitasHistoricasByMascota(idMascota);
    }
}