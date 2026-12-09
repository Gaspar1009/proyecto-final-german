package com.gestionhotel.service;

import com.gestionhotel.dto.LoginRequest;
import com.gestionhotel.dto.RegistroRequest;
import com.gestionhotel.model.Usuario;
import com.gestionhotel.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Usuario registrar(RegistroRequest request) {
        if (request.getEmail() == null || request.getPassword() == null || request.getNombre() == null) {
            throw new RuntimeException("Todos los campos son obligatorios");
        }
        if (usuarioRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("El correo electrónico ya está registrado");
        }
        Usuario usuario = new Usuario();
        usuario.setNombre(request.getNombre());
        usuario.setEmail(request.getEmail());
        usuario.setPassword(passwordEncoder.encode(request.getPassword()));
        return usuarioRepository.save(usuario);
    }

    public Usuario login(LoginRequest request) {
        Optional<Usuario> userOpt = usuarioRepository.findByEmail(request.getEmail());
        if (userOpt.isPresent()) {
            Usuario usuario = userOpt.get();
            if (passwordEncoder.matches(request.getPassword(), usuario.getPassword())) {
                return usuario;
            }
        }
        throw new RuntimeException("Credenciales inválidas: correo o contraseña incorrectos");
    }
}
