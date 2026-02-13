package com.cibertec.lp2.sesion7_thymeleaf3.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cibertec.lp2.sesion7_thymeleaf3.model.Venta;

public interface VentaRepository extends JpaRepository<Venta, Long>{
	
	List<Venta> findByActivo(Integer activo);
 
}
