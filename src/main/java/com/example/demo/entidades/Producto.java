package com.example.demo.entidades;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.Getter;
import lombok.Setter;

@Entity // Marca la clase como entidad persistente gestionada por JPA.
@Table(name = "productos") // Especifica el nombre de la tabla en la base de datos.
@Getter
@Setter
public class Producto { //

    @Id // Define la clave primaria.
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Gestiona el autoincremento por la BD.
    private Long id;

    private String nombre; //
    private Double precio; //

}