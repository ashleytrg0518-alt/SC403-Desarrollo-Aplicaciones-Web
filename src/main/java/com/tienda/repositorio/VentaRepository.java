package com.tienda.repositorio;
import com.tienda.modelo.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
public interface VentaRepository extends JpaRepository<Venta,Long> { java.util.List<Venta> findByFacturaId(Long id); }