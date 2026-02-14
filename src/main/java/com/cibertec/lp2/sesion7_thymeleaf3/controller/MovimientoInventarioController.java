package com.cibertec.lp2.sesion7_thymeleaf3.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.cibertec.lp2.sesion7_thymeleaf3.model.MovimientoInventario;
import com.cibertec.lp2.sesion7_thymeleaf3.model.TipoMovimiento;
import com.cibertec.lp2.sesion7_thymeleaf3.service.MovimientoInventarioService;
import com.cibertec.lp2.sesion7_thymeleaf3.service.ProductoService;
import com.cibertec.lp2.sesion7_thymeleaf3.service.UsuarioSistemaService;

@Controller
public class MovimientoInventarioController {

    private final MovimientoInventarioService movimientoInventarioService;
    private final ProductoService productoService;
    private final UsuarioSistemaService usuarioSistemaService;

    public MovimientoInventarioController(MovimientoInventarioService movimientoInventarioService,
            ProductoService productoService,
            UsuarioSistemaService usuarioSistemaService) {
        this.movimientoInventarioService = movimientoInventarioService;
        this.productoService = productoService;
        this.usuarioSistemaService = usuarioSistemaService;
    }

    @GetMapping("/movimientos")
    public String listar(Model model) {
        model.addAttribute("movimientos", movimientoInventarioService.listar());
        model.addAttribute("movimiento", new MovimientoInventario());
        model.addAttribute("tipos", TipoMovimiento.values());
        model.addAttribute("productos", productoService.listarActivos());
        model.addAttribute("usuarios", usuarioSistemaService.listarActivos());
        return "movimientos/lista";
    }

    @PostMapping("/movimientos/registrar")
    public String registrar(MovimientoInventario movimiento, RedirectAttributes redirectAttributes) {
        try {
            movimientoInventarioService.registrar(movimiento);
            redirectAttributes.addFlashAttribute("ok", "Movimiento registrado correctamente.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/movimientos";
    }
}
