package com.tienda.repositorio;
import com.tienda.modelo.Constante;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ConstanteRepository extends JpaRepository<Constante,Long> { java.util.Optional<Constante> findByAtributo(String atributo); }