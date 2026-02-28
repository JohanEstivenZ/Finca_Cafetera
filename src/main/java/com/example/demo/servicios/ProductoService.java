package com.example.demo.servicios;

import com.example.demo.entidades.Producto;
import com.example.demo.repositorios.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository repository;

    public List<Producto> listarTodos() {
        return repository.findAll();
    }

    public Optional<Producto> obtenerPorId(Long id) {
        return repository.findById(id);
    }

    public Producto guardar(Producto producto) {
        validarProducto(producto);
        return repository.save(producto);
    }

    public Optional<Producto> actualizar(Long id, Producto detallesProducto) {
        return repository.findById(id).map(productoExistente -> {
            validarProducto(detallesProducto);

            productoExistente.setNombre(detallesProducto.getNombre());
            productoExistente.setPrecio(detallesProducto.getPrecio());
            return repository.save(productoExistente);
        });
    }

    public boolean eliminar(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }

    private void validarProducto(Producto producto) {
        if (producto.getPrecio() != null && producto.getPrecio() < 0) {
            throw new IllegalArgumentException("El precio del producto no puede ser negativo.");
        }

        if (producto.getNombre() == null || producto.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del producto no puede estar vacío.");
        }
    }
}