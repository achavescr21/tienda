package Practica4.tienda.controller;

import Practica4.tienda.domain.Producto;
import Practica4.tienda.service.CategoriaService;
import Practica4.tienda.service.ProductoService;
import Practica4.tienda.service.storage.FirebaseStorageService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
@Controller
@RequestMapping("/producto")
public class ProductoController {
    private final ProductoService service;
    private final CategoriaService categoriaService;
    private final FirebaseStorageService storageService;
    public ProductoController(ProductoService service, CategoriaService categoriaService, FirebaseStorageService storageService) {
        this.service = service;
        this.categoriaService = categoriaService;
        this.storageService = storageService;
    }
    @GetMapping({"", "/"})
    public String raizProducto() {
        return "redirect:/producto/listado";
    }
    @GetMapping("/listado")
    public String listado(Model model) {
        var productos = service.getProductos(false);
        model.addAttribute("productos", productos);
        return "producto/listado";
    }
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("producto", new Producto());
        model.addAttribute("categorias", categoriaService.getCategorias(true));
        return "producto/modifica";
    }
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Producto producto,
                          @RequestParam("imagenFile") MultipartFile imagenFile) {
        try {
            if (!imagenFile.isEmpty()) {
                String url = storageService.cargaImagen(imagenFile, "productos", producto.getDescripcion());
                producto.setRutaImagen(url);
            }
        } catch (Exception e) {
            System.out.println("⚠️ Error al subir imagen: " + e.getMessage());
        }
        service.save(producto);
        return "redirect:/producto/listado";
    }
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        var prod = service.getProducto(id);
        if (prod == null) {
            return "redirect:/producto/nuevo";
        }
        model.addAttribute("producto", prod);
        model.addAttribute("categorias", categoriaService.getCategorias(true));
        return "producto/modifica";
    }
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/producto/listado";
    }
}
