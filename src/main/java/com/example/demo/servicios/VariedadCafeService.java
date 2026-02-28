package com.example.demo.servicios;

import com.example.demo.entidades.VariedadCafe;
import com.example.demo.repositorios.VariedadCafeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VariedadCafeService {

    @Autowired
    private VariedadCafeRepository repository;

    public List<VariedadCafe> listarTodos() {
        return repository.findAll();
    }

    public VariedadCafe guardar(VariedadCafe variedadCafe) {
        return repository.save(variedadCafe);
    }
}