package com.tienda.servicio;

import com.tienda.modelo.Producto;
import com.tienda.repositorio.ProductoRepository;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductoService {
    private final ProductoRepository productoRepository;
    public ProductoService(ProductoRepository productoRepository) { this.productoRepository = productoRepository; }

    @Transactional(readOnly=true)
    public List<Producto> getProductos(boolean soloActivos) {
        return soloActivos ? productoRepository.findByActivoTrue() : productoRepository.findAll();
    }
    @Transactional(readOnly=true)
    public List<Producto> consultaDerivada(BigDecimal precioInf, BigDecimal precioSup) {
        return productoRepository.findByPrecioBetweenOrderByPrecioAsc(precioInf, precioSup);
    }
    @Transactional(readOnly=true)
    public List<Producto> consultaJPQL(BigDecimal precioInf, BigDecimal precioSup) {
        return productoRepository.consultaJPQL(precioInf, precioSup);
    }
    @Transactional(readOnly=true)
    public List<Producto> consultaSQL(BigDecimal precioInf, BigDecimal precioSup) {
        return productoRepository.consultaSQL(precioInf, precioSup);
    }
    @Transactional(readOnly=true)
    public List<Producto> consultaAmpliada(Long categoriaId, BigDecimal minimo, BigDecimal maximo, boolean disponibles) {
        if (minimo == null) minimo = BigDecimal.ZERO;
        if (maximo == null) maximo = new BigDecimal("999999999");
        if (minimo.signum() < 0 || maximo.compareTo(minimo) < 0)
            throw new IllegalArgumentException("El rango de precios no es válido.");
        return productoRepository.consultaAmpliada(categoriaId, minimo, maximo, disponibles);
    }
}
