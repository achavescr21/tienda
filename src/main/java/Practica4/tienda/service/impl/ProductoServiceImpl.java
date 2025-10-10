package Practica4.tienda.service.impl;

import Practica4.tienda.dao.ProductoDao;
import Practica4.tienda.domain.Producto;
import Practica4.tienda.service.ProductoService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.List;
@Service
public class ProductoServiceImpl implements ProductoService {
    private final ProductoDao dao;
    public ProductoServiceImpl(ProductoDao dao) { this.dao = dao; }
    @Override @Transactional(readOnly = true)
    public List<Producto> getProductos(boolean soloActivos) {
        List<Producto> lista = dao.findAll();
        if (!soloActivos) return lista;
        List<Producto> activas = new ArrayList<>();
        for (Producto p : lista) {
            if (p != null && p.isActivo()) activas.add(p);
        }
        return activas;
    }
    @Override @Transactional(readOnly = true)
    public List<Producto> getProductosPorCategoria(Long idCategoria, boolean soloActivos) {
        List<Producto> lista = (idCategoria == null) ? dao.findAll() : dao.findByCategoria_IdCategoria(idCategoria);
        if (!soloActivos) return lista;
        List<Producto> activas = new ArrayList<>();
        for (Producto p : lista) {
            if (p != null && p.isActivo()) activas.add(p);
        }
        return activas;
    }
    @Override @Transactional(readOnly = true)
    public long getTotalProductosActivos() { return dao.countByActivoTrue(); }
    @Override @Transactional(readOnly = true)
    public Producto getProducto(Long id) { return dao.findById(id).orElse(null); }
    @Override @Transactional
    public Producto save(Producto p) { return dao.save(p); }
    @Override @Transactional
    public void delete(Long id) { dao.deleteById(id); }
}
