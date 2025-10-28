package com.universidadcundinamarca.veterinaria.controller;

import com.universidadcundinamarca.veterinaria.model.Cita;
import com.universidadcundinamarca.veterinaria.service.CitaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/citas")
@Tag(name = "Citas", description = "Gestión de citas médicas y consultas específicas")
public class CitaController {

    @Autowired
    private CitaService citaService;

    // GET /api/citas
    @Operation(summary = "Obtener todas las citas", description = "Recupera una lista completa de todas las citas registradas.")
    @GetMapping
    public ResponseEntity<List<Cita>> getAllCitas() {
        List<Cita> citas = citaService.findAll();
        return ResponseEntity.ok(citas);
    }

    // GET /api/citas/{id}
    @Operation(summary = "Buscar cita por ID", description = "Busca una cita específica usando su identificador único (ID).")
    @GetMapping("/{id}")
    public ResponseEntity<Cita> getCitaById(@PathVariable Integer id) {
        return citaService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/citas
    @Operation(summary = "Crear nueva cita", description = "Registra una nueva cita en la base de datos.")
    @PostMapping
    public ResponseEntity<Cita> createCita(@RequestBody Cita cita) {
        try {
            Cita nuevaCita = citaService.save(cita);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevaCita);
        } catch (IllegalArgumentException e) {
            // Captura la excepción de validación de FK del servicio
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    // PUT /api/citas/{id}
    @Operation(summary = "Actualizar cita", description = "Modifica los datos de una cita existente por su ID.")
    @PutMapping("/{id}")
    public ResponseEntity<Cita> updateCita(@PathVariable Integer id, @RequestBody Cita citaDetails) {
        return citaService.findById(id)
                .map(citaExistente -> {
                    citaExistente.setFechaHora(citaDetails.getFechaHora());
                    citaExistente.setMotivo(citaDetails.getMotivo());
                    citaExistente.setEstado(citaDetails.getEstado());
                    // Actualiza FKS si vienen en el detalle (Mascota/Veterinario)
                    if (citaDetails.getMascota() != null) citaExistente.setMascota(citaDetails.getMascota());
                    if (citaDetails.getVeterinario() != null) citaExistente.setVeterinario(citaDetails.getVeterinario());

                    Cita actualizado = citaService.save(citaExistente);
                    return ResponseEntity.ok(actualizado);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /api/citas/{id}
    @Operation(summary = "Eliminar cita", description = "Elimina una cita de la base de datos por su ID.")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCita(@PathVariable Integer id) {
        if (citaService.findById(id).isPresent()) {
            citaService.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // CONSULTA 2: Citas pendientes de un veterinario
    @Operation(summary = "CONSULTA 2: Citas pendientes de veterinario", description = "Muestra las citas futuras (a partir de la hora actual) y programadas (estado='Programada') de un veterinario, buscando por su registro profesional.")
    @GetMapping("/consulta/pendiente/veterinario/{registro}")
    public ResponseEntity<List<Cita>> getCitasPendientesByVeterinario(@PathVariable("registro") String registro) {
        List<Cita> citas = citaService.findCitasPendientesByVeterinario(registro);
        return ResponseEntity.ok(citas);
    }

    // CONSULTA 4: Citas históricas de una mascota
    @Operation(summary = "CONSULTA 4: Historial de citas por mascota", description = "Muestra todas las citas que ha tenido una mascota específica. Retorna una lista de arrays [fecha_hora, motivo, estado, nombre_veterinario].")
    @GetMapping("/consulta/historial/mascota/{idMascota}")
    public ResponseEntity<List<Object[]>> getCitasHistoricasByMascota(@PathVariable("idMascota") Integer idMascota) {
        List<Object[]> historial = citaService.findCitasHistoricasByMascota(idMascota);
        return ResponseEntity.ok(historial);
    }
}