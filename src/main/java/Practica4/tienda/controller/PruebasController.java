package Practica4.tienda.controller;

import Practica4.tienda.service.CategoriaService;
import Practica4.tienda.service.ProductoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller
@RequestMapping("/pruebas")
public class PruebasController {
    private final CategoriaService categoriaService;
    private final ProductoService productoService;
    public PruebasController(CategoriaService c, ProductoService p){
        this.categoriaService=c; this.productoService=p;
    }
    @GetMapping({"/listado","/listado/{idCategoria}"})
    public String listado(Model model, @PathVariable(required=false) Long idCategoria){
        var categorias = categoriaService.getCategorias(true);
        var productos = (idCategoria==null)
                ? productoService.getProductos(true)
                : productoService.getProductosPorCategoria(idCategoria, true);
        model.addAttribute("categorias", categorias);
        model.addAttribute("productos", productos);
        model.addAttribute("idCategoriaActiva", idCategoria);
        model.addAttribute("totalProductos", productoService.getTotalProductosActivos());
        return "pruebas/listado";
    }
}
