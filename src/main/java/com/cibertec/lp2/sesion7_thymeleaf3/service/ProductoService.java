package com.cibertec.lp2.sesion7_thymeleaf3.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cibertec.lp2.sesion7_thymeleaf3.model.Producto;
import com.cibertec.lp2.sesion7_thymeleaf3.repository.ProductoRepository;

@Service
@Transactional
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<Producto> listarActivos() {
        return productoRepository.findByActivoTrue();
    }

    public Producto buscar(Long id) {
        return productoRepository.findById(id).orElse(null);
    }

    public void guardar(Producto producto) {
        productoRepository.save(producto);
    }

    public List<Producto> productosBajoStock() {
        return listarActivos().stream()
                .filter(p -> p.getStockActual() <= p.getStockMinimo())
                .toList();
    }
}
