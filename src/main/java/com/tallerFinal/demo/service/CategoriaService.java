package com.tallerFinal.demo.service;

import com.tallerFinal.demo.models.Categoria;
import com.tallerFinal.demo.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepo;

    public List<Categoria> listarTodas() {
        return categoriaRepo.findAll();
    }
}