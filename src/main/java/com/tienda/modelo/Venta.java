package com.tienda.modelo;
import jakarta.persistence.*;
@Entity public class Venta {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 public Long getId(){return id;}
 private Long productoId;
 public Long getProductoId(){return productoId;} public void setProductoId(Long v){productoId=v;}
 private String descripcion;
 public String getDescripcion(){return descripcion;} public void setDescripcion(String v){descripcion=v;}
 private int cantidad;
 public int getCantidad(){return cantidad;} public void setCantidad(int v){cantidad=v;}
 private java.math.BigDecimal precio;
 public java.math.BigDecimal getPrecio(){return precio;} public void setPrecio(java.math.BigDecimal v){precio=v;}
 @ManyToOne(optional=false) private Factura factura; public void setFactura(Factura f){factura=f;} public Factura getFactura(){return factura;}
}