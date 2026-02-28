package com.example.demo.entidades;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity // Marca la clase como entidad persistente gestionada por JPA.
@Table(name = "variedad_cafe") // Especifica el nombre de la tabla en la base de datos.
@Getter
@Setter
public class VariedadCafe { //

    @Id // Define la clave primaria.
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Gestiona el autoincremento por la BD.
    private Long id;
    // vamos a agregar resricciones a las columnas para evitar que sean nulos
    @Column(nullable = false)
    private String nombre; //
    @Column(nullable = false)
    private String origen; //
    @Column(nullable = false)
    private Integer altitudOptima; //

}