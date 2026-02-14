package com.cibertec.lp2.sesion7_thymeleaf3.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cibertec.lp2.sesion7_thymeleaf3.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}
