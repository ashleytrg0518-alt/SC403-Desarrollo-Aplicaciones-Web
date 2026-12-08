package com.tienda.controlador;
import com.tienda.modelo.Categoria;
import com.tienda.repositorio.CategoriaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller
@RequestMapping("/categoria")
public class CategoriaController {
 private final CategoriaRepository repo;
 public CategoriaController(CategoriaRepository repo){this.repo=repo;}
 @GetMapping("/listado") public String listado(Model model){model.addAttribute("categorias",repo.findAll());return "categoria/listado";}
 @PostMapping("/guardar") public String guardar(@RequestParam(required=false) Long id,@RequestParam String descripcion,RedirectAttributes flash){
  if(descripcion==null || descripcion.isBlank()){flash.addFlashAttribute("error","La descripción es obligatoria.");return "redirect:/categoria/listado";}
  Categoria c=(id==null)?new Categoria():repo.findById(id).orElse(new Categoria());
  c.setDescripcion(descripcion.trim());repo.save(c);flash.addFlashAttribute("todoOk","Categoría guardada.");return "redirect:/categoria/listado";
 }
}
