package com.cibertec.lp2.sesion7_thymeleaf3.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import com.cibertec.lp2.sesion7_thymeleaf3.Sesion7Thymeleaf3Application;
import com.cibertec.lp2.sesion7_thymeleaf3.model.Usuario;
import com.cibertec.lp2.sesion7_thymeleaf3.model.Venta;
import com.cibertec.lp2.sesion7_thymeleaf3.repository.UsuarioRepository;
import com.cibertec.lp2.sesion7_thymeleaf3.service.UsuarioService;

@Controller
public class UsuarioController {
 @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/usuarios")
    public String listar(Model model) {
        model.addAttribute("usuarios", usuarioService.listarActivos());
        return "usuarios/lista";
    }
    
    @GetMapping("/usuarios/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "usuarios/formulario";
    }


    @PostMapping("/usuarios/guardar")
    public String guardar(Usuario usuario) {
        usuarioService.guardar(usuario);
        return "redirect:/usuarios";
    }

    @GetMapping("/usuarios/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("usuario", usuarioService.buscar(id));
        return "usuarios/formulario";
    }

    @GetMapping("/usuarios/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        usuarioService.eliminarLogico(id);
        return "redirect:/usuarios";
    }

}
