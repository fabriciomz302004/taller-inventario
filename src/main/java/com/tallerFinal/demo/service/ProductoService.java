package com.tallerFinal.demo.service;

import com.tallerFinal.demo.models.Producto;
import com.tallerFinal.demo.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepo;

    public List<Producto> listarTodos() {
        return productoRepo.findAll();
    }

    public void guardar(Producto producto) {
        productoRepo.save(producto);
    }

    public void eliminar(Long id) {
        productoRepo.deleteById(id);
    }


    public Producto obtenerPorId(Long id) {
        return productoRepo.findById(id).orElse(null);
    }


}