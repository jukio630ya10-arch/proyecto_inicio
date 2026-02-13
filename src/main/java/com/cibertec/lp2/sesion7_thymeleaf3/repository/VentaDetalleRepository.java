package com.cibertec.lp2.sesion7_thymeleaf3.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.cibertec.lp2.sesion7_thymeleaf3.model.VentaDetalle;

public interface VentaDetalleRepository extends JpaRepository<VentaDetalle, Long> {

    List<VentaDetalle> findByVentaId(Long ventaId);

}
