package Practica4.tienda.dao;

import Practica4.tienda.domain.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ProductoDao extends JpaRepository<Producto, Long> {
    List<Producto> findByCategoria_IdCategoria(Long idCategoria);
    long countByActivoTrue();
}
