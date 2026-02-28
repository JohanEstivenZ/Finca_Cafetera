package com.example.demo.controladores;

import com.example.demo.entidades.VariedadCafe;
import com.example.demo.servicios.VariedadCafeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cafes")
public class VariedadCafeController {

    @Autowired
    private VariedadCafeService service;


    @GetMapping
    public ResponseEntity<List<VariedadCafe>> listar() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @PostMapping
    public ResponseEntity<VariedadCafe> crear(@RequestBody VariedadCafe variedadCafe) {
        VariedadCafe nuevoVariedadCafe = service.guardar(variedadCafe);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoVariedadCafe);
    }

}