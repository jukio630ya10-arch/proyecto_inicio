package com.cibertec.lp2.sesion7_thymeleaf3.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cibertec.lp2.sesion7_thymeleaf3.model.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    List<Producto> findByActivoTrue();

    List<Producto> findByActivoTrueAndStockActualLessThanEqual(Integer stockMinimo);
}
