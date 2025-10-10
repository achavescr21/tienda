package Practica4.tienda.service;

import Practica4.tienda.domain.Producto;
import java.util.List;

public interface ProductoService {
    List<Producto> getProductos(boolean soloActivos);
    List<Producto> getProductosPorCategoria(Long idCategoria, boolean soloActivos);
    long getTotalProductosActivos();
    Producto getProducto(Long id);
    Producto save(Producto p);
    void delete(Long id);
}
