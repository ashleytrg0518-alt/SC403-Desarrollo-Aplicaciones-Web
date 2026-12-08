package com.tienda.modelo;
import jakarta.persistence.*;
@Entity public class Usuario {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 public Long getId(){return id;}
 @Column(unique=true,nullable=false)
 private String username;
 public String getUsername(){return username;} public void setUsername(String v){username=v;}
 private String password;
 public String getPassword(){return password;} public void setPassword(String v){password=v;}
 private String nombre;
 public String getNombre(){return nombre;} public void setNombre(String v){nombre=v;}
 private String correo;
 public String getCorreo(){return correo;} public void setCorreo(String v){correo=v;}
 private boolean activo;
 public boolean getActivo(){return activo;} public void setActivo(boolean v){activo=v;}
 @ManyToMany(fetch=FetchType.EAGER) @JoinTable(name="usuario_rol") private java.util.Set<Rol> roles=new java.util.HashSet<>(); public java.util.Set<Rol> getRoles(){return roles;}
}