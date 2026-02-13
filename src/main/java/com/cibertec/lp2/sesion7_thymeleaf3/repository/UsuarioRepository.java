package com.cibertec.lp2.sesion7_thymeleaf3.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cibertec.lp2.sesion7_thymeleaf3.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long>{
		
	List<Usuario> findByActivo(Integer activo);
}
