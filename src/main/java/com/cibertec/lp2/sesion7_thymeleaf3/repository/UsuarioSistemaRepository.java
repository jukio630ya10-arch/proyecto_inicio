package com.cibertec.lp2.sesion7_thymeleaf3.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cibertec.lp2.sesion7_thymeleaf3.model.UsuarioSistema;

public interface UsuarioSistemaRepository extends JpaRepository<UsuarioSistema, Long> {
    List<UsuarioSistema> findByActivoTrue();
}
