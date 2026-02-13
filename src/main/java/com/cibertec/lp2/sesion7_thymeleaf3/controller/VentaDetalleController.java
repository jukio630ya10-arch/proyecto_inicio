package com.cibertec.lp2.sesion7_thymeleaf3.controller;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.cibertec.lp2.sesion7_thymeleaf3.model.Venta;
import com.cibertec.lp2.sesion7_thymeleaf3.model.VentaDetalle;
import com.cibertec.lp2.sesion7_thymeleaf3.repository.VentaDetalleRepository;
import com.cibertec.lp2.sesion7_thymeleaf3.repository.VentaRepository;
import com.cibertec.lp2.sesion7_thymeleaf3.service.VentaDetalleService;


@Controller
@RequestMapping("/ventas/{ventaId}/detalle")
public class VentaDetalleController {


    @Autowired
    private VentaDetalleService detalleService;

    @GetMapping
    public String verDetalle(@PathVariable Long ventaId, Model model)
 {

        Venta venta = detalleService.obtenerVenta(ventaId);

        model.addAttribute("venta", venta);
        model.addAttribute("detalle", new VentaDetalle());
        model.addAttribute("detalles", venta.getDetalles());


        return "ventas/detalle";
        
    }

    @GetMapping("/editar/{detalleId}")
    public String editarDetalle(@PathVariable Long ventaId,
                                @PathVariable Long detalleId,
                                Model model)
 {

        Venta venta = detalleService.obtenerVenta(ventaId);
        VentaDetalle detalle = detalleService.buscarDetalle(detalleId);

        model.addAttribute("venta", venta);
        model.addAttribute("detalle", detalle);
        model.addAttribute("detalles", venta.getDetalles());

        return "ventas/detalle";
    }
    @PostMapping("/agregar")
    public String guardarDetalle(@PathVariable Long ventaId,
                                 VentaDetalle detalle) {

        detalleService.guardarDetalle(ventaId, detalle);

        return "redirect:/ventas/" + ventaId + "/detalle";
    }

}


