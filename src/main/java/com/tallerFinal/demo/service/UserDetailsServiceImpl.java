package com.tallerFinal.demo.service;

import java.util.ArrayList;
import java.util.List;

import com.tallerFinal.demo.models.Rol;
import com.tallerFinal.demo.models.Usuario;
import com.tallerFinal.demo.repository.UsuarioRepository;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private UsuarioRepository repo;

    @Override
    public UserDetails loadUserByUsername(String nombre) {
        Optional<Usuario> user = repo.findByUsername(nombre);
        List<GrantedAuthority> permisos = new ArrayList<>();
        for (Rol r : user.get().getRoles()) {
            permisos.add(new SimpleGrantedAuthority(r.getNombre()));
        }
        return new User(user.get().getUsername(), user.get().getPassword(), permisos);
    }
}