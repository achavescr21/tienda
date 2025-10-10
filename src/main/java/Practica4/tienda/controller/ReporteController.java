package Practica4.tienda.controller;

import Practica4.tienda.domain.Categoria;
import Practica4.tienda.domain.Producto;
import Practica4.tienda.domain.Usuario;
import Practica4.tienda.service.CategoriaService;
import Practica4.tienda.service.ProductoService;
import Practica4.tienda.service.UsuarioService;
import jakarta.servlet.http.HttpServletResponse;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.stereotype.Controller;
import org.springframework.util.ResourceUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/reportes")
public class ReporteController {

    private final CategoriaService categoriaService;
    private final ProductoService productoService;
    private final UsuarioService usuarioService;

    public ReporteController(CategoriaService categoriaService,
                             ProductoService productoService,
                             UsuarioService usuarioService) {
        this.categoriaService = categoriaService;
        this.productoService = productoService;
        this.usuarioService = usuarioService;
    }

    @GetMapping({"", "/"})
    public String inicio() {
        return "reportes/listado";
    }

    @GetMapping("/categorias")
    public void reporteCategorias(HttpServletResponse response) throws Exception {
        List<Categoria> categorias = categoriaService.getCategorias(true);

        File file = ResourceUtils.getFile("classpath:reporteCategorias.jrxml");
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        JRBeanCollectionDataSource data = new JRBeanCollectionDataSource(categorias);

        Map<String, Object> parametros = new HashMap<>();
        parametros.put("createdBy", "TechShop");

        JasperPrint print = JasperFillManager.fillReport(jasperReport, parametros, data);

        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "inline; filename=categorias.pdf");

        JasperExportManager.exportReportToPdfStream(print, response.getOutputStream());
    }

    @GetMapping("/productos")
    public void reporteProductos(HttpServletResponse response) throws Exception {
        List<Producto> productos = productoService.getProductos(true);

        File file = ResourceUtils.getFile("classpath:reporteProductos.jrxml");
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        JRBeanCollectionDataSource data = new JRBeanCollectionDataSource(productos);

        Map<String, Object> parametros = new HashMap<>();
        parametros.put("createdBy", "TechShop");

        JasperPrint print = JasperFillManager.fillReport(jasperReport, parametros, data);

        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "inline; filename=productos.pdf");

        JasperExportManager.exportReportToPdfStream(print, response.getOutputStream());
    }

    @GetMapping("/usuarios")
    public void reporteUsuarios(HttpServletResponse response) throws Exception {
        List<Usuario> usuarios = usuarioService.getUsuarios(true);

        File file = ResourceUtils.getFile("classpath:reporteUsuarios.jrxml");
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        JRBeanCollectionDataSource data = new JRBeanCollectionDataSource(usuarios);

        Map<String, Object> parametros = new HashMap<>();
        parametros.put("createdBy", "TechShop");

        JasperPrint print = JasperFillManager.fillReport(jasperReport, parametros, data);

        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "inline; filename=usuarios.pdf");

        JasperExportManager.exportReportToPdfStream(print, response.getOutputStream());
    }
}
