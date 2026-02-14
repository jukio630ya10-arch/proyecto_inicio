package com.cibertec.lp2.sesion7_thymeleaf3.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.cibertec.lp2.sesion7_thymeleaf3.model.UsuarioSistema;
import com.cibertec.lp2.sesion7_thymeleaf3.service.UsuarioSistemaService;

@Controller
public class UsuarioSistemaController {

    private final UsuarioSistemaService usuarioSistemaService;

    public UsuarioSistemaController(UsuarioSistemaService usuarioSistemaService) {
        this.usuarioSistemaService = usuarioSistemaService;
    }

    @GetMapping("/usuarios-sistema")
    public String listar(Model model) {
        model.addAttribute("usuarios", usuarioSistemaService.listarActivos());
        return "usuarios_sistema/lista";
    }

    @GetMapping("/usuarios-sistema/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("usuario", new UsuarioSistema());
        return "usuarios_sistema/formulario";
    }

    @GetMapping("/usuarios-sistema/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("usuario", usuarioSistemaService.buscar(id));
        return "usuarios_sistema/formulario";
    }

    @PostMapping("/usuarios-sistema/guardar")
    public String guardar(UsuarioSistema usuario) {
        usuarioSistemaService.guardar(usuario);
        return "redirect:/usuarios-sistema";
    }
}
