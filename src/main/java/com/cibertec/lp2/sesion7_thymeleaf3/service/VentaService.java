package com.cibertec.lp2.sesion7_thymeleaf3.service;

import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cibertec.lp2.sesion7_thymeleaf3.model.Venta;
import com.cibertec.lp2.sesion7_thymeleaf3.repository.VentaRepository;

@Service
@Transactional
public class VentaService {

    @Autowired
    private VentaRepository ventaRepository;

    // LISTAR
    public List<Venta> listar() {
        return ventaRepository.findAll();
    }

    // BUSCAR
    public Venta buscar(Long id) {
        return ventaRepository.findById(id).orElse(null);
    }

    // GUARDAR
    public Venta registrarVenta(Venta venta) {
        venta.setFecha(Date.valueOf(LocalDate.now()));
        venta.setTotal(BigDecimal.ZERO);
        return ventaRepository.save(venta);
    }

    // ELIMINAR
    public void eliminar(Long id) {
        ventaRepository.deleteById(id);
    }
}
