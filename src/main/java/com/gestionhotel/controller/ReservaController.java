package com.gestionhotel.controller;

import com.gestionhotel.model.Reserva;
import com.gestionhotel.service.ReservaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reservas")
@CrossOrigin(origins = "*")
@Tag(name = "2. Reservas", description = "Operaciones CRUD de reservas usando JPA y EntityManager")
public class ReservaController {

    private final ReservaService reservaService;

    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    @PostMapping
    @Operation(summary = "Crear una nueva reserva")
    public ResponseEntity<?> crear(@Valid @RequestBody Reserva reserva) {
        try {
            Reserva creada = reservaService.crearReserva(reserva);
            return ResponseEntity.status(HttpStatus.CREATED).body(creada);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping
    @Operation(summary = "Listar todas las reservas")
    public ResponseEntity<List<Reserva>> listar() {
        return ResponseEntity.ok(reservaService.listarReservas());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar reserva por ID")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {
        Reserva reserva = reservaService.buscarPorId(id);
        if (reserva == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Reserva no encontrada"));
        }
        return ResponseEntity.ok(reserva);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar una reserva existente")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @Valid @RequestBody Reserva reserva) {
        Reserva actualizada = reservaService.actualizarReserva(id, reserva);
        if (actualizada == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Reserva no encontrada"));
        }
        return ResponseEntity.ok(actualizada);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar una reserva por ID")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        boolean eliminada = reservaService.eliminarReserva(id);
        if (!eliminada) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Reserva no encontrada"));
        }
        return ResponseEntity.ok(Map.of("mensaje", "Reserva eliminada correctamente"));
    }
}
