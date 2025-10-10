package Practica4.tienda.dao;

import Practica4.tienda.domain.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CategoriaDao extends JpaRepository<Categoria, Long> { }
