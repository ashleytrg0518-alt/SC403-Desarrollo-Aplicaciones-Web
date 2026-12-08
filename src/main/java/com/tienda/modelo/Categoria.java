package com.tienda.modelo;
import jakarta.persistence.*;
@Entity public class Categoria { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; @Column(nullable=false) private String descripcion; public Long getId(){return id;} public String getDescripcion(){return descripcion;} public void setDescripcion(String v){descripcion=v;} public void setId(Long v){id=v;} }
