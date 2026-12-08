package com.tienda.controlador;

import com.tienda.repositorio.ProductoRepository;
import com.tienda.repositorio.CategoriaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ProductoController {
    private final ProductoRepository productos;
    private final CategoriaRepository categorias;
    public ProductoController(ProductoRepository productos, CategoriaRepository categorias) {
        this.productos = productos;
        this.categorias = categorias;
    }
    @GetMapping({"/producto/listado", "/catalogo"})
    public String listado(@RequestParam(required=false) Long categoriaId, Model model) {
        var visibles = productos.findByActivoTrue().stream()
            .filter(p -> categoriaId == null || p.getCategoria().getId().equals(categoriaId))
            .toList();
        model.addAttribute("productos", visibles);
        model.addAttribute("categorias", categorias.findAll());
        model.addAttribute("categoriaId", categoriaId);
        return "producto/listado";
    }
}
