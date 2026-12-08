package com.tienda.modelo;
import jakarta.persistence.*;
@Entity public class Constante {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 public Long getId(){return id;}
 @Column(unique=true,nullable=false)
 private String atributo;
 public String getAtributo(){return atributo;} public void setAtributo(String v){atributo=v;}
 private String valor;
 public String getValor(){return valor;} public void setValor(String v){valor=v;}
}