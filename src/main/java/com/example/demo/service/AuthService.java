package com.example.demo.service;


import com.example.demo.entities.Usuarios;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service


public class AuthService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public Usuarios login(String email, String password) {

        // buscar usuario por email
        Usuarios usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Email no existe"));

        // comparar contraseña
        if (!usuario.getPassword().equals(password)) {
            throw new RuntimeException("Contraseña incorrecta");
        }

        return usuario; // login correcto
    }
}