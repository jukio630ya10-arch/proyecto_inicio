package com.cibertec.lp2.sesion7_thymeleaf3.service;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cibertec.lp2.sesion7_thymeleaf3.model.Venta;
import com.cibertec.lp2.sesion7_thymeleaf3.model.VentaDetalle;
import com.cibertec.lp2.sesion7_thymeleaf3.repository.VentaDetalleRepository;
import com.cibertec.lp2.sesion7_thymeleaf3.repository.VentaRepository;

@Service
@Transactional
	public class VentaDetalleService {

	    @Autowired
	    private VentaRepository ventaRepository;

	    @Autowired
	    private VentaDetalleRepository detalleRepository;

	    public Venta obtenerVenta(Long ventaId) {
	        return ventaRepository.findById(ventaId).orElseThrow();
	    }

	    public void guardarDetalle(Long ventaId, VentaDetalle detalle) {

	        Venta venta = obtenerVenta(ventaId);

	        detalle.setVenta(venta);
	        detalleRepository.save(detalle);

	        BigDecimal subtotal = detalle.getPrecio()
	                .multiply(BigDecimal.valueOf(detalle.getCantidad()));

	        venta.setTotal(venta.getTotal().add(subtotal));

	        ventaRepository.save(venta);
	    }

	    public VentaDetalle buscarDetalle(Long id) {
	        return detalleRepository.findById(id).orElseThrow();
	    }
	

}
