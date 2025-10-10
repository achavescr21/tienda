package Practica4.tienda.service;

import Practica4.tienda.domain.Categoria;
import java.util.List;

public interface CategoriaService {
    List<Categoria> getCategorias(boolean soloActivos);
    Categoria getCategoria(Long id);
    Categoria save(Categoria c);
    void delete(Long id);
}
