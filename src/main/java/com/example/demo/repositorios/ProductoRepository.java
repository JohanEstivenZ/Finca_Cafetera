package com.example.demo.repositorios;

import com.example.demo.entidades.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository //
public interface ProductoRepository extends JpaRepository<Producto, Long> { //
    // No requiere código manual, Spring Data lo genera por ti.
}