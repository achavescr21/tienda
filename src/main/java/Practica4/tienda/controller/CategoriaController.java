package Practica4.tienda.controller;

import Practica4.tienda.domain.Categoria;
import Practica4.tienda.service.CategoriaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller
@RequestMapping("/categoria")
public class CategoriaController {
    private final CategoriaService service;
    public CategoriaController(CategoriaService service) {
        this.service = service;
    }
    @GetMapping({"", "/"})
    public String raizCategoria() {
        return "redirect:/categoria/listado";
    }
    @GetMapping("/listado")
    public String listado(Model model) {
        var categorias = service.getCategorias(false);
        model.addAttribute("categorias", categorias);
        return "categoria/listado";
    }
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("categoria", new Categoria());
        return "categoria/modifica";
    }
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Categoria categoria) {
        service.save(categoria);
        return "redirect:/categoria/listado";
    }
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        var cat = service.getCategoria(id);
        if (cat == null) {
            return "redirect:/categoria/nuevo";
        }
        model.addAttribute("categoria", cat);
        return "categoria/modifica";
    }
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/categoria/listado";
    }
}

