package com.universidadcundinamarca.veterinaria.service;

import com.universidadcundinamarca.veterinaria.model.Mascota;
import java.util.List;
import java.util.Optional;

public interface MascotaService {
    List<Mascota> findAll();
    Optional<Mascota> findById(Integer id);
    Mascota save(Mascota mascota);
    void deleteById(Integer id);

    // CONSULTA 1
    List<Mascota> findMascotasByClienteDocumento(String documentoCliente);

    // CONSULTA 3
    List<Object[]> countMascotasByEspecie();
}