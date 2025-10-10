package Practica4.tienda.service.impl;

import Practica4.tienda.dao.UsuarioDao;
import Practica4.tienda.domain.Usuario;
import Practica4.tienda.service.UsuarioService;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioDao dao;

    public UsuarioServiceImpl(UsuarioDao dao) {
        this.dao = dao;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Usuario> getUsuarios(boolean soloActivos) {
        List<Usuario> lista = dao.findAll();
        if (!soloActivos) {
            return lista;
        }
        List<Usuario> activos = new ArrayList<>();
        for (Usuario u : lista) {
            if (u != null && u.isActivo()) {
                activos.add(u);
            }
        }
        return activos;
    }

    @Override
    @Transactional(readOnly = true)
    public Usuario getUsuario(Long id) {
        return dao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Usuario save(Usuario u) {
        return dao.save(u);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        dao.deleteById(id);
    }
}
