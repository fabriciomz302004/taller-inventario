package com.tallerFinal.demo.service;

import com.tallerFinal.demo.repository.RolRepository;
import com.tallerFinal.demo.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class UsuarioService {
    @Autowired
    private UsuarioRepository repo;
    @Autowired
    private RolRepository rolRepo;
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public void registrar(com.tallerFinal.demo.models.Usuario usuario) {
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        rolRepo.findById(1L).ifPresent(rol -> {
            usuario.getRoles().add(rol);
        });
        repo.save(usuario);
    }
}