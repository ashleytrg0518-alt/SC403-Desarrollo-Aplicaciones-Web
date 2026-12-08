package com.tienda.modelo;
import jakarta.persistence.*;
@Entity public class Factura {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 public Long getId(){return id;}
 private String usuario;
 public String getUsuario(){return usuario;} public void setUsuario(String v){usuario=v;}
 private java.time.LocalDateTime fecha;
 public java.time.LocalDateTime getFecha(){return fecha;} public void setFecha(java.time.LocalDateTime v){fecha=v;}
 private java.math.BigDecimal total;
 public java.math.BigDecimal getTotal(){return total;} public void setTotal(java.math.BigDecimal v){total=v;}
 @Enumerated(EnumType.STRING)
 private EstadoFactura estado;
 public EstadoFactura getEstado(){return estado;} public void setEstado(EstadoFactura v){estado=v;}
}