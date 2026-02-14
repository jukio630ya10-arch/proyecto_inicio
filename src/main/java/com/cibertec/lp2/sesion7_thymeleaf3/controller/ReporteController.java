package com.cibertec.lp2.sesion7_thymeleaf3.controller;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.cibertec.lp2.sesion7_thymeleaf3.service.ReporteService;

@Controller
public class ReporteController {

    private final ReporteService reporteService;

    public ReporteController(ReporteService reporteService) {
        this.reporteService = reporteService;
    }

    @GetMapping("/reportes")
    public String vista() {
        return "reportes/index";
    }

    @GetMapping("/reportes/inventario.pdf")
    public ResponseEntity<byte[]> inventarioPdf() {
        byte[] data = reporteService.generarPdfInventario();
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=inventario.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(data);
    }

    @GetMapping("/reportes/inventario.xlsx")
    public ResponseEntity<byte[]> inventarioExcel() {
        byte[] data = reporteService.generarExcelInventario();
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=inventario.xlsx")
                .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(data);
    }
}
