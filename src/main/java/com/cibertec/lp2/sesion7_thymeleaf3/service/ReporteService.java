package com.cibertec.lp2.sesion7_thymeleaf3.service;

import java.io.ByteArrayOutputStream;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import com.cibertec.lp2.sesion7_thymeleaf3.model.Producto;
import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

@Service
public class ReporteService {

    private final ProductoService productoService;

    public ReporteService(ProductoService productoService) {
        this.productoService = productoService;
    }

    public byte[] generarExcelInventario() {
        List<Producto> productos = productoService.listarActivos();

        try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream output = new ByteArrayOutputStream()) {
            Sheet sheet = workbook.createSheet("Inventario");
            Row header = sheet.createRow(0);
            header.createCell(0).setCellValue("Código");
            header.createCell(1).setCellValue("Producto");
            header.createCell(2).setCellValue("Categoría");
            header.createCell(3).setCellValue("Stock");
            header.createCell(4).setCellValue("Stock mínimo");
            header.createCell(5).setCellValue("Precio");

            int rowNum = 1;
            for (Producto p : productos) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(p.getCodigo());
                row.createCell(1).setCellValue(p.getNombre());
                row.createCell(2).setCellValue(p.getCategoria().getNombre());
                row.createCell(3).setCellValue(p.getStockActual());
                row.createCell(4).setCellValue(p.getStockMinimo());
                row.createCell(5).setCellValue(p.getPrecioUnitario().doubleValue());
            }

            workbook.write(output);
            return output.toByteArray();
        } catch (Exception e) {
            throw new IllegalStateException("No se pudo generar el Excel.", e);
        }
    }

    public byte[] generarPdfInventario() {
        List<Producto> productos = productoService.listarActivos();

        try (ByteArrayOutputStream output = new ByteArrayOutputStream()) {
            Document document = new Document();
            PdfWriter.getInstance(document, output);
            document.open();
            document.add(new Paragraph("Reporte de Inventario"));
            document.add(new Paragraph(" "));

            PdfPTable table = new PdfPTable(6);
            table.setWidthPercentage(100);
            addHeader(table, "Código");
            addHeader(table, "Producto");
            addHeader(table, "Categoría");
            addHeader(table, "Stock");
            addHeader(table, "Min.");
            addHeader(table, "Precio");

            for (Producto p : productos) {
                table.addCell(p.getCodigo());
                table.addCell(p.getNombre());
                table.addCell(p.getCategoria().getNombre());
                table.addCell(String.valueOf(p.getStockActual()));
                table.addCell(String.valueOf(p.getStockMinimo()));
                table.addCell(String.valueOf(p.getPrecioUnitario()));
            }

            document.add(table);
            document.close();
            return output.toByteArray();
        } catch (Exception e) {
            throw new IllegalStateException("No se pudo generar el PDF.", e);
        }
    }

    private void addHeader(PdfPTable table, String text) {
        PdfPCell cell = new PdfPCell(new Phrase(text));
        table.addCell(cell);
    }
}
