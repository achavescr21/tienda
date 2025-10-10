package Practica4.tienda.service.impl;

import Practica4.tienda.dao.CategoriaDao;
import Practica4.tienda.domain.Categoria;
import Practica4.tienda.service.CategoriaService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.List;
@Service
public class CategoriaServiceImpl implements CategoriaService {
    private final CategoriaDao dao;
    public CategoriaServiceImpl(CategoriaDao dao) { this.dao = dao; }
    @Override
    @Transactional(readOnly = true)
    public List<Categoria> getCategorias(boolean soloActivos) {
        List<Categoria> lista = dao.findAll();
        if (!soloActivos) return lista;
        List<Categoria> activas = new ArrayList<>();
        for (Categoria c : lista) {
            if (c != null && c.isActivo()) activas.add(c);
        }
        return activas;
    }
    @Override @Transactional(readOnly = true)
    public Categoria getCategoria(Long id) { return dao.findById(id).orElse(null); }
    @Override @Transactional
    public Categoria save(Categoria c) { return dao.save(c); }
    @Override @Transactional
    public void delete(Long id) { dao.deleteById(id); }
}
