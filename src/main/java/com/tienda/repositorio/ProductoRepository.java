package com.tienda.repositorio;

import com.tienda.modelo.Producto;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/** Consultas basadas en RecursosLec08 y ampliación de la práctica 2. */
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    List<Producto> findByActivoTrue();
    @org.springframework.data.jpa.repository.Lock(jakarta.persistence.LockModeType.PESSIMISTIC_WRITE)
    @Query("select p from Producto p where p.id=:id") java.util.Optional<Producto> bloquear(@Param("id") Long id);

    // Ejemplo de consulta derivada (semana 8).
    List<Producto> findByPrecioBetweenOrderByPrecioAsc(BigDecimal precioInf, BigDecimal precioSup);

    // Ejemplo JPQL (semana 8).
    @Query("SELECT p FROM Producto p WHERE p.precio BETWEEN :precioInf AND :precioSup ORDER BY p.precio ASC")
    List<Producto> consultaJPQL(@Param("precioInf") BigDecimal precioInf, @Param("precioSup") BigDecimal precioSup);

    // Ejemplo SQL nativo (semana 8), adaptado al esquema H2 de demostración.
    @Query(value="SELECT * FROM producto p WHERE p.precio BETWEEN :precioInf AND :precioSup ORDER BY p.precio ASC", nativeQuery=true)
    List<Producto> consultaSQL(@Param("precioInf") BigDecimal precioInf, @Param("precioSup") BigDecimal precioSup);

    // Práctica 2: consulta ampliada JPQL por categoría, rango y existencias.
    @Query("SELECT p FROM Producto p WHERE (:categoriaId IS NULL OR p.categoria.id = :categoriaId) " +
           "AND p.precio BETWEEN :minimo AND :maximo " +
           "AND (:disponibles = false OR p.existencias > 0) " +
           "AND p.activo = true ORDER BY p.precio ASC, p.descripcion ASC")
    List<Producto> consultaAmpliada(@Param("categoriaId") Long categoriaId,
        @Param("minimo") BigDecimal minimo, @Param("maximo") BigDecimal maximo,
        @Param("disponibles") boolean disponibles);
}
