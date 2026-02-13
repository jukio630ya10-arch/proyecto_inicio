package com.cibertec.lp2.sesion7_thymeleaf3.controller;

import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.cibertec.lp2.sesion7_thymeleaf3.model.Usuario;
import com.cibertec.lp2.sesion7_thymeleaf3.model.Venta;
import com.cibertec.lp2.sesion7_thymeleaf3.repository.VentaRepository;
import com.cibertec.lp2.sesion7_thymeleaf3.service.UsuarioService;
import com.cibertec.lp2.sesion7_thymeleaf3.service.VentaService;

import jakarta.transaction.Transactional;

import com.cibertec.lp2.sesion7_thymeleaf3.repository.UsuarioRepository;

@Controller
public class VentaController {
	@Autowired
	private VentaService ventaService;

	@Autowired
	private UsuarioService usuarioService;

	@GetMapping("/ventas")
	public String listar(Model model) {
	    model.addAttribute("ventas", ventaService.listar());
	    return "ventas/lista";
	}
	@PostMapping("/ventas/guardar")
	public String guardar(Venta venta) {

	    Venta v = ventaService.registrarVenta(venta);

	    return "redirect:/ventas/" + v.getId() + "/detalle";
	}


	@GetMapping("/ventas/nuevo")
	public String nuevo(Model model) {
	    model.addAttribute("venta", new Venta());
	    model.addAttribute("usuarios", usuarioService.listarActivos());
	    return "ventas/formulario";
	}

	@GetMapping("/ventas/editar/{id}")
	public String editar(@PathVariable Long id, Model model) {
	    model.addAttribute("venta", ventaService.buscar(id));
	    model.addAttribute("usuarios", usuarioService.listarActivos());
	    return "ventas/formulario";
	}

	@GetMapping("/ventas/eliminar/{id}")
	public String eliminar(@PathVariable Long id) {
	    ventaService.eliminar(id);
	    return "redirect:/ventas";
	}

}
