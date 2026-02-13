package com.cibertec.lp2.sesion7_thymeleaf3.model;

import java.math.BigDecimal;

import jakarta.persistence.*;
@Entity
@Table(name = "venta_detalle")
public class VentaDetalle {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(name = "producto", nullable = false, length = 255)
	    private String producto;

	    @Column(name = "cantidad", nullable = false)
	    private Integer cantidad;

	    @Column(name = "precio", nullable = false, precision = 10, scale = 2)
	    private BigDecimal  precio;

	    // Relación con Venta (muchos detalles pertenecen a una venta)
	    @ManyToOne
	    @JoinColumn(name = "venta_id", nullable = false)
	    private Venta venta;

	    // Getters y Setters
	    public Long getId() { return id; }
	    public void setId(Long id) { this.id = id; }

	    public String getProducto() { return producto; }
	    public void setProducto(String producto) { this.producto = producto; }

	    public Integer getCantidad() { return cantidad; }
	    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }

	    public BigDecimal  getPrecio() { return precio; }
	    public void setPrecio(BigDecimal  precio) { this.precio = precio; }

	    public Venta getVenta() { return venta; }
	    public void setVenta(Venta venta) { this.venta = venta; }
	}

 
