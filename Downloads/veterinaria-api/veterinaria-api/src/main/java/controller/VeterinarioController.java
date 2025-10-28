package com.universidadcundinamarca.veterinaria.controller;

import com.universidadcundinamarca.veterinaria.model.Veterinario;
import com.universidadcundinamarca.veterinaria.service.VeterinarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/veterinarios")
@Tag(name = "Veterinarios", description = "Gestión de veterinarios y consultas de rendimiento")
public class VeterinarioController {

    @Autowired
    private VeterinarioService veterinarioService;

    // GET /api/veterinarios
    @Operation(summary = "Obtener todos los veterinarios", description = "Recupera una lista completa de todos los veterinarios registrados.")
    @GetMapping
    public ResponseEntity<List<Veterinario>> getAllVeterinarios() {
        List<Veterinario> veterinarios = veterinarioService.findAll();
        return ResponseEntity.ok(veterinarios);
    }

    // GET /api/veterinarios/{id}
    @Operation(summary = "Buscar veterinario por ID", description = "Busca un veterinario específico usando su identificador único (ID).")
    @GetMapping("/{id}")
    public ResponseEntity<Veterinario> getVeterinarioById(@PathVariable Integer id) {
        return veterinarioService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/veterinarios
    @Operation(summary = "Crear nuevo veterinario", description = "Registra un nuevo veterinario en la base de datos.")
    @PostMapping
    public ResponseEntity<Veterinario> createVeterinario(@RequestBody Veterinario veterinario) {
        try {
            Veterinario nuevoVeterinario = veterinarioService.save(veterinario);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevoVeterinario);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    // PUT /api/veterinarios/{id}
    @Operation(summary = "Actualizar veterinario", description = "Modifica los datos de un veterinario existente por su ID.")
    @PutMapping("/{id}")
    public ResponseEntity<Veterinario> updateVeterinario(@PathVariable Integer id, @RequestBody Veterinario veterinarioDetails) {
        return veterinarioService.findById(id)
                .map(veterinarioExistente -> {
                    veterinarioExistente.setNombre(veterinarioDetails.getNombre());
                    veterinarioExistente.setEspecialidad(veterinarioDetails.getEspecialidad());
                    veterinarioExistente.setRegistroProfesional(veterinarioDetails.getRegistroProfesional());
                    Veterinario actualizado = veterinarioService.save(veterinarioExistente);
                    return ResponseEntity.ok(actualizado);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /api/veterinarios/{id}
    @Operation(summary = "Eliminar veterinario", description = "Elimina un veterinario de la base de datos por su ID.")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVeterinario(@PathVariable Integer id) {
        if (veterinarioService.findById(id).isPresent()) {
            veterinarioService.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // CONSULTA 5: Veterinarios que más citas han atendido
    @Operation(summary = "CONSULTA 5: Veterinarios más activos", description = "Muestra la lista de veterinarios ordenados por el total de citas que han atendido. Retorna una lista de arrays [nombre_veterinario, total_citas].")
    @GetMapping("/consulta/top-atencion")
    public ResponseEntity<List<Object[]>> getTopVeterinariosByCitas() {
        List<Object[]> topVeterinarios = veterinarioService.findTopVeterinariosByCitasAtendidas();
        return ResponseEntity.ok(topVeterinarios);
    }
}