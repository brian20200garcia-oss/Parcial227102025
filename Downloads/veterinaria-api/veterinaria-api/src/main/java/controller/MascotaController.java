package com.universidadcundinamarca.veterinaria.controller;

import com.universidadcundinamarca.veterinaria.model.Mascota;
import com.universidadcundinamarca.veterinaria.service.MascotaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/mascotas")
@Tag(name = "Mascotas", description = "Gestión de mascotas y consultas específicas")
public class MascotaController {

    @Autowired
    private MascotaService mascotaService;

    // GET /api/mascotas
    @Operation(summary = "Obtener todas las mascotas", description = "Recupera una lista completa de todas las mascotas registradas.")
    @GetMapping
    public ResponseEntity<List<Mascota>> getAllMascotas() {
        List<Mascota> mascotas = mascotaService.findAll();
        return ResponseEntity.ok(mascotas);
    }

    // GET /api/mascotas/{id}
    @Operation(summary = "Buscar mascota por ID", description = "Busca una mascota específica usando su identificador único (ID).")
    @GetMapping("/{id}")
    public ResponseEntity<Mascota> getMascotaById(@PathVariable Integer id) {
        return mascotaService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/mascotas
    @Operation(summary = "Crear nueva mascota", description = "Registra una nueva mascota en la base de datos.")
    @PostMapping
    public ResponseEntity<Mascota> createMascota(@RequestBody Mascota mascota) {
        try {
            Mascota nuevaMascota = mascotaService.save(mascota);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevaMascota);
        } catch (IllegalArgumentException e) {
            // Captura la excepción de validación de FK del servicio
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    // PUT /api/mascotas/{id}
    @Operation(summary = "Actualizar mascota", description = "Modifica los datos de una mascota existente por su ID.")
    @PutMapping("/{id}")
    public ResponseEntity<Mascota> updateMascota(@PathVariable Integer id, @RequestBody Mascota mascotaDetails) {
        return mascotaService.findById(id)
                .map(mascotaExistente -> {
                    mascotaExistente.setNombre(mascotaDetails.getNombre());
                    mascotaExistente.setEspecie(mascotaDetails.getEspecie());
                    mascotaExistente.setRaza(mascotaDetails.getRaza());
                    mascotaExistente.setSexo(mascotaDetails.getSexo());
                    mascotaExistente.setFechaNac(mascotaDetails.getFechaNac());
                    // Asegura que el cliente FK se mantenga o se actualice si viene en el detalle
                    if (mascotaDetails.getCliente() != null) {
                        mascotaExistente.setCliente(mascotaDetails.getCliente());
                    }
                    Mascota actualizado = mascotaService.save(mascotaExistente);
                    return ResponseEntity.ok(actualizado);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /api/mascotas/{id}
    @Operation(summary = "Eliminar mascota", description = "Elimina una mascota de la base de datos por su ID.")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMascota(@PathVariable Integer id) {
        if (mascotaService.findById(id).isPresent()) {
            mascotaService.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // CONSULTA 1: Mascotas por Documento de Cliente
    @Operation(summary = "CONSULTA 1: Mascotas por documento de cliente", description = "Lista todas las mascotas registradas que pertenecen a un cliente, buscando por su número de documento.")
    @GetMapping("/consulta/cliente/documento/{documento}")
    public ResponseEntity<List<Mascota>> getMascotasByClienteDocumento(@PathVariable("documento") String documento) {
        List<Mascota> mascotas = mascotaService.findMascotasByClienteDocumento(documento);
        if (mascotas.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(mascotas);
    }

    // CONSULTA 3: Total de mascotas agrupadas por especie
    @Operation(summary = "CONSULTA 3: Total de mascotas agrupadas por especie", description = "Muestra el total de mascotas existentes, agrupadas por su especie. Retorna una lista de arrays [especie, total_count].")
    @GetMapping("/consulta/especie/total")
    public ResponseEntity<List<Object[]>> countMascotasByEspecie() {
        List<Object[]> resultados = mascotaService.countMascotasByEspecie();
        return ResponseEntity.ok(resultados);
    }
}