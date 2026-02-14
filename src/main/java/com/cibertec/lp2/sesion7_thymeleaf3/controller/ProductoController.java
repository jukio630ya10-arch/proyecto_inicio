package com.cibertec.lp2.sesion7_thymeleaf3.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.cibertec.lp2.sesion7_thymeleaf3.model.Producto;
import com.cibertec.lp2.sesion7_thymeleaf3.service.CategoriaService;
import com.cibertec.lp2.sesion7_thymeleaf3.service.ProductoService;

@Controller
public class ProductoController {

    private final ProductoService productoService;
    private final CategoriaService categoriaService;

    public ProductoController(ProductoService productoService, CategoriaService categoriaService) {
        this.productoService = productoService;
        this.categoriaService = categoriaService;
    }

    @GetMapping("/productos")
    public String listar(Model model) {
        model.addAttribute("productos", productoService.listarActivos());
        model.addAttribute("alertas", productoService.productosBajoStock());
        return "productos/lista";
    }

    @GetMapping("/productos/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("producto", new Producto());
        model.addAttribute("categorias", categoriaService.listar());
        return "productos/formulario";
    }

    @GetMapping("/productos/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("producto", productoService.buscar(id));
        model.addAttribute("categorias", categoriaService.listar());
        return "productos/formulario";
    }

    @PostMapping("/productos/guardar")
    public String guardar(Producto producto) {
        productoService.guardar(producto);
        return "redirect:/productos";
    }
}
