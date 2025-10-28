package com.universidadcundinamarca.veterinaria.service.impl;

import com.universidadcundinamarca.veterinaria.model.Veterinario;
import com.universidadcundinamarca.veterinaria.repository.VeterinarioRepository;
import com.universidadcundinamarca.veterinaria.service.VeterinarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class VeterinarioServiceImpl implements VeterinarioService {

    @Autowired
    private VeterinarioRepository veterinarioRepository;

    @Override
    public List<Veterinario> findAll() {
        return veterinarioRepository.findAll();
    }

    @Override
    public Optional<Veterinario> findById(Integer id) {
        return veterinarioRepository.findById(id);
    }

    @Override
    public Veterinario save(Veterinario veterinario) {
        return veterinarioRepository.save(veterinario);
    }

    @Override
    public void deleteById(Integer id) {
        veterinarioRepository.deleteById(id);
    }

    // CONSULTA 5: Implementación de la consulta nativa
    @Override
    public List<Object[]> findTopVeterinariosByCitasAtendidas() {
        return veterinarioRepository.findTopVeterinariosByCitasAtendidas();
    }
}