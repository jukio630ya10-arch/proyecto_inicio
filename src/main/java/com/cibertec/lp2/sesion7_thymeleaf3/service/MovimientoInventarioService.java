package com.cibertec.lp2.sesion7_thymeleaf3.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cibertec.lp2.sesion7_thymeleaf3.model.MovimientoInventario;
import com.cibertec.lp2.sesion7_thymeleaf3.model.Producto;
import com.cibertec.lp2.sesion7_thymeleaf3.model.TipoMovimiento;
import com.cibertec.lp2.sesion7_thymeleaf3.repository.MovimientoInventarioRepository;
import com.cibertec.lp2.sesion7_thymeleaf3.repository.ProductoRepository;

@Service
@Transactional
public class MovimientoInventarioService {

    private final MovimientoInventarioRepository movimientoInventarioRepository;
    private final ProductoRepository productoRepository;

    public MovimientoInventarioService(MovimientoInventarioRepository movimientoInventarioRepository,
            ProductoRepository productoRepository) {
        this.movimientoInventarioRepository = movimientoInventarioRepository;
        this.productoRepository = productoRepository;
    }

    public List<MovimientoInventario> listar() {
        return movimientoInventarioRepository.findByOrderByFechaDesc();
    }

    public void registrar(MovimientoInventario movimiento) {
        Producto producto = productoRepository.findById(movimiento.getProducto().getId())
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado"));

        int cantidad = movimiento.getCantidad();
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero.");
        }

        int nuevoStock = producto.getStockActual();
        if (movimiento.getTipo() == TipoMovimiento.ENTRADA) {
            nuevoStock += cantidad;
        } else {
            nuevoStock -= cantidad;
            if (nuevoStock < 0) {
                throw new IllegalArgumentException("Stock insuficiente para salida.");
            }
        }

        producto.setStockActual(nuevoStock);
        productoRepository.save(producto);

        movimiento.setProducto(producto);
        movimiento.setFecha(LocalDateTime.now());
        movimientoInventarioRepository.save(movimiento);
    }
}
