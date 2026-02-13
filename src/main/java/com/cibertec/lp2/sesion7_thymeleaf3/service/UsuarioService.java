package com.cibertec.lp2.sesion7_thymeleaf3.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cibertec.lp2.sesion7_thymeleaf3.model.Usuario;
import com.cibertec.lp2.sesion7_thymeleaf3.repository.UsuarioRepository;

@Service
@Transactional
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<Usuario> listarActivos() {
        return usuarioRepository.findByActivo(0);
    }

    public Usuario buscar(Long id) {
        return usuarioRepository.findById(id).orElse(null);
    }

    public void guardar(Usuario usuario) {
        usuarioRepository.save(usuario);
    }

    public void eliminarLogico(Long id) {
        Usuario u = buscar(id);
        if (u != null) {
            u.setActivo(1);
            usuarioRepository.save(u);
        }
    }
}

