package com.universidadcundinamarca.veterinaria.controller;

import com.universidadcundinamarca.veterinaria.model.Cliente;
import com.universidadcundinamarca.veterinaria.service.ClienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/clientes")
@Tag(name = "Clientes", description = "Gestión completa de los clientes dueños de mascotas")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    // GET /api/clientes
    @Operation(summary = "Obtener todos los clientes", description = "Recupera una lista completa de todos los clientes registrados.")
    @GetMapping
    public ResponseEntity<List<Cliente>> getAllClientes() {
        List<Cliente> clientes = clienteService.findAll();
        return ResponseEntity.ok(clientes);
    }

    // GET /api/clientes/{id}
    @Operation(summary = "Buscar cliente por ID", description = "Busca un cliente específico usando su identificador único (ID).")
    @GetMapping("/{id}")
    public ResponseEntity<Cliente> getClienteById(@PathVariable Integer id) {
        return clienteService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/clientes
    @Operation(summary = "Crear nuevo cliente", description = "Registra un nuevo cliente en la base de datos.")
    @PostMapping
    public ResponseEntity<Cliente> createCliente(@RequestBody Cliente cliente) {
        try {
            Cliente nuevoCliente = clienteService.save(cliente);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevoCliente);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    // PUT /api/clientes/{id}
    @Operation(summary = "Actualizar cliente", description = "Modifica los datos de un cliente existente por su ID.")
    @PutMapping("/{id}")
    public ResponseEntity<Cliente> updateCliente(@PathVariable Integer id, @RequestBody Cliente clienteDetails) {
        return clienteService.findById(id)
                .map(clienteExistente -> {
                    clienteExistente.setNombre(clienteDetails.getNombre());
                    clienteExistente.setDocumento(clienteDetails.getDocumento());
                    clienteExistente.setTelefono(clienteDetails.getTelefono());
                    clienteExistente.setCorreo(clienteDetails.getCorreo());
                    clienteExistente.setDireccion(clienteDetails.getDireccion());
                    Cliente actualizado = clienteService.save(clienteExistente);
                    return ResponseEntity.ok(actualizado);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /api/clientes/{id}
    @Operation(summary = "Eliminar cliente", description = "Elimina un cliente de la base de datos por su ID.")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCliente(@PathVariable Integer id) {
        if (clienteService.findById(id).isPresent()) {
            clienteService.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}