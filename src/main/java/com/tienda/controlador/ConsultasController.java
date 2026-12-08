package com.tienda.controlador;

import com.tienda.servicio.ProductoService;
import com.tienda.repositorio.CategoriaRepository;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.tienda.modelo.Producto;

/** Adaptación del ConsultaController de RecursosLec08 y consulta ampliada. */
@Controller
@RequestMapping("/consultas")
public class ConsultasController {
    private final ProductoService productoService;
    private final CategoriaRepository categoriaRepository;
    public ConsultasController(ProductoService productoService, CategoriaRepository categoriaRepository) {
        this.productoService = productoService;
        this.categoriaRepository = categoriaRepository;
    }
    @GetMapping({"", "/listado"})
    public String listado(Model model) {
        return render(model, productoService.getProductos(true), null, null, null, false, "Listado de productos", null);
    }
    @GetMapping("/ampliada")
    public String ampliada(@RequestParam(required=false) Long categoriaId,
            @RequestParam(required=false) BigDecimal minimo,
            @RequestParam(required=false) BigDecimal maximo,
            @RequestParam(defaultValue="false") boolean disponibles, Model model) {
        try {
            return render(model, productoService.consultaAmpliada(categoriaId,minimo,maximo,disponibles),
                    categoriaId,minimo,maximo,disponibles,"Consulta ampliada (JPQL)",null);
        } catch (IllegalArgumentException ex) {
            return render(model,List.of(),categoriaId,minimo,maximo,disponibles,"Consulta ampliada (JPQL)",ex.getMessage());
        }
    }
    @PostMapping("/consultaDerivada")
    public String consultaDerivada(@RequestParam BigDecimal precioInf, @RequestParam BigDecimal precioSup, Model model) {
        return consultaRango(model,precioInf,precioSup,"Derivada");
    }
    @PostMapping("/consultaJPQL")
    public String consultaJPQL(@RequestParam BigDecimal precioInf, @RequestParam BigDecimal precioSup, Model model) {
        return consultaRango(model,precioInf,precioSup,"JPQL");
    }
    @PostMapping("/consultaSQL")
    public String consultaSQL(@RequestParam BigDecimal precioInf, @RequestParam BigDecimal precioSup, Model model) {
        return consultaRango(model,precioInf,precioSup,"SQL");
    }
    private String consultaRango(Model model,BigDecimal inf,BigDecimal sup,String tipo) {
        if(inf == null || sup == null || inf.signum()<0 || sup.compareTo(inf)<0)
            return render(model,List.of(),null,inf,sup,false,"Consulta "+tipo,"Rango de precios no válido.");
        List<Producto> lista = switch(tipo) {
            case "Derivada" -> productoService.consultaDerivada(inf,sup);
            case "JPQL" -> productoService.consultaJPQL(inf,sup);
            default -> productoService.consultaSQL(inf,sup);
        };
        return render(model,lista,null,inf,sup,false,"Consulta "+tipo,null);
    }
    private String render(Model model,List<Producto> productos,Long categoriaId,BigDecimal minimo,
            BigDecimal maximo,boolean disponibles,String titulo,String error) {
        model.addAttribute("productos",productos);
        model.addAttribute("categorias",categoriaRepository.findAll());
        model.addAttribute("categoriaId",categoriaId);
        model.addAttribute("minimo",minimo);
        model.addAttribute("maximo",maximo);
        model.addAttribute("precioInf",minimo);
        model.addAttribute("precioSup",maximo);
        model.addAttribute("disponibles",disponibles);
        model.addAttribute("tituloConsulta",titulo);
        model.addAttribute("total",productos.size());
        model.addAttribute("error",error);
        return "consultas/listado";
    }
}
