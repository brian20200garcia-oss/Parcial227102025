package com.universidadcundinamarca.veterinaria.service;

import com.universidadcundinamarca.veterinaria.model.Veterinario;
import java.util.List;
import java.util.Optional;

public interface VeterinarioService {
    List<Veterinario> findAll();
    Optional<Veterinario> findById(Integer id);
    Veterinario save(Veterinario veterinario);
    void deleteById(Integer id);

    // CONSULTA 5
    List<Object[]> findTopVeterinariosByCitasAtendidas();
}