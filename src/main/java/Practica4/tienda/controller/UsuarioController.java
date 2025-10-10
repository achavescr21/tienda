package Practica4.tienda.controller;

import Practica4.tienda.domain.Usuario;
import Practica4.tienda.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/usuario")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @GetMapping({"", "/"})
    public String raizUsuario() {
        return "redirect:/usuario/listado";
    }

    @GetMapping("/listado")
    public String listado(Model model) {
        var usuarios = service.getUsuarios(false);
        model.addAttribute("usuarios", usuarios);
        return "usuario/listado";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "usuario/modifica";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Usuario usuario) {
        service.save(usuario);
        return "redirect:/usuario/listado";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        var u = service.getUsuario(id);
        if (u == null) {
            return "redirect:/usuario/nuevo";
        }
        model.addAttribute("usuario", u);
        return "usuario/modifica";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/usuario/listado";
    }
}
