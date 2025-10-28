package com.universidadcundinamarca.veterinaria.repository;

import com.universidadcundinamarca.veterinaria.model.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query; // <-- IMPORTACIÓN CLAVE
import org.springframework.data.repository.query.Param; // <-- IMPORTACIÓN CLAVE
import org.springframework.stereotype.Repository;
import java.util.List; // <-- IMPORTACIÓN CLAVE

@Repository
public interface MascotaRepository extends JpaRepository<Mascota, Integer> {

    // CONSULTA 1: Mascotas por Documento de Cliente
    @Query(
            value = "SELECT m.* FROM mascota m JOIN cliente c ON m.id_cliente = c.id_cliente WHERE c.documento = :documentoCliente",
            nativeQuery = true
    )
    List<Mascota> findMascotasByClienteDocumento(@Param("documentoCliente") String documentoCliente);


    // CONSULTA 3: Total de mascotas agrupadas por especie (Retorna Object[] {especie, total})
    @Query(
            value = "SELECT especie, COUNT(id_mascota) as total FROM mascota GROUP BY especie ORDER BY total DESC",
            nativeQuery = true
    )
    List<Object[]> countMascotasByEspecie();
}