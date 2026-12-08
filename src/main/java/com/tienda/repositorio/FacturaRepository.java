package com.tienda.repositorio;
import com.tienda.modelo.Factura;
import org.springframework.data.jpa.repository.JpaRepository;
public interface FacturaRepository extends JpaRepository<Factura,Long> { java.util.List<Factura> findByUsuario(String usuario); }