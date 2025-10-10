package Practica4.tienda.service;

import Practica4.tienda.domain.Usuario;
import java.util.List;

public interface UsuarioService {

    List<Usuario> getUsuarios(boolean soloActivos);

    Usuario getUsuario(Long id);

    Usuario save(Usuario u);

    void delete(Long id);
}
