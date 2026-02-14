package com.cibertec.lp2.sesion7_thymeleaf3.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cibertec.lp2.sesion7_thymeleaf3.model.UsuarioSistema;
import com.cibertec.lp2.sesion7_thymeleaf3.repository.UsuarioSistemaRepository;

@Service
@Transactional
public class UsuarioSistemaService {

    private final UsuarioSistemaRepository usuarioSistemaRepository;

    public UsuarioSistemaService(UsuarioSistemaRepository usuarioSistemaRepository) {
        this.usuarioSistemaRepository = usuarioSistemaRepository;
    }

    public List<UsuarioSistema> listarActivos() {
        return usuarioSistemaRepository.findByActivoTrue();
    }

    public UsuarioSistema buscar(Long id) {
        return usuarioSistemaRepository.findById(id).orElse(null);
    }

    public void guardar(UsuarioSistema usuario) {
        usuarioSistemaRepository.save(usuario);
    }
}
