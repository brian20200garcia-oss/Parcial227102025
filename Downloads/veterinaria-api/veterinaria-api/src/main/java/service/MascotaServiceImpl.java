package com.universidadcundinamarca.veterinaria.service.impl;

import com.universidadcundinamarca.veterinaria.model.Mascota;
import com.universidadcundinamarca.veterinaria.repository.MascotaRepository;
import com.universidadcundinamarca.veterinaria.service.MascotaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MascotaServiceImpl implements MascotaService {

    @Autowired
    private MascotaRepository mascotaRepository;

    @Override
    public List<Mascota> findAll() {
        return mascotaRepository.findAll();
    }

    @Override
    public Optional<Mascota> findById(Integer id) {
        return mascotaRepository.findById(id);
    }

    @Override
    public Mascota save(Mascota mascota) {
        // Validación de FK: La mascota debe estar asociada a un cliente.
        if (mascota.getCliente() == null || mascota.getCliente().getIdCliente() == null) {
            throw new IllegalArgumentException("La mascota debe estar asociada a un cliente.");
        }
        return mascotaRepository.save(mascota);
    }

    @Override
    public void deleteById(Integer id) {
        mascotaRepository.deleteById(id);
    }

    // CONSULTA 1: Implementación de la consulta nativa
    @Override
    public List<Mascota> findMascotasByClienteDocumento(String documentoCliente) {
        return mascotaRepository.findMascotasByClienteDocumento(documentoCliente);
    }

    // CONSULTA 3: Implementación de la consulta nativa
    @Override
    public List<Object[]> countMascotasByEspecie() {
        return mascotaRepository.countMascotasByEspecie();
    }
}