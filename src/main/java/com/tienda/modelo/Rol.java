package com.tienda.modelo;
import jakarta.persistence.*;
@Entity public class Rol {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 public Long getId(){return id;}
 @Column(unique=true,nullable=false)
 private String rol;
 public String getRol(){return rol;} public void setRol(String v){rol=v;}
}