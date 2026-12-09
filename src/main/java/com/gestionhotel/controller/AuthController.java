package com.gestionhotel.controller;

import com.gestionhotel.dto.LoginRequest;
import com.gestionhotel.dto.RegistroRequest;
import com.gestionhotel.model.Usuario;
import com.gestionhotel.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
@Tag(name = "1. Autenticación", description = "Registro y Login de usuarios con contraseña encriptada (BCrypt)")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/registro")
    @Operation(summary = "Registrar nuevo usuario", description = "Guarda el usuario en MySQL encriptando su contraseña con BCrypt")
    public ResponseEntity<?> registrar(@RequestBody RegistroRequest request) {
        try {
            Usuario nuevo = authService.registrar(request);
            return ResponseEntity.ok(Map.of(
                "mensaje", "Usuario registrado con éxito",
                "id", nuevo.getId(),
                "nombre", nuevo.getNombre(),
                "email", nuevo.getEmail()
            ));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/login")
    @Operation(summary = "Iniciar sesión", description = "Valida el correo y compara la contraseña con el hash encriptado")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            Usuario usuario = authService.login(request);
            return ResponseEntity.ok(Map.of(
                "mensaje", "Login exitoso",
                "usuario", usuario.getNombre(),
                "email", usuario.getEmail(),
                "rol", usuario.getRol()
            ));
        } catch (RuntimeException e) {
            return ResponseEntity.status(401).body(Map.of("error", e.getMessage()));
        }
    }
}
