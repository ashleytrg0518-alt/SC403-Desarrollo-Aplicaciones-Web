package com.tienda.repositorio;
import com.tienda.modelo.Rol;
import org.springframework.data.jpa.repository.JpaRepository;
public interface RolRepository extends JpaRepository<Rol,Long> { java.util.Optional<Rol> findByRol(String rol); }