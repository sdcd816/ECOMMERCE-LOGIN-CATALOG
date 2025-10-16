package com.ecommerce.auth.domain.model.gateway;
import com.ecommerce.auth.domain.model.PageModel;
import com.ecommerce.auth.domain.model.Usuario;

import java.util.List;


public interface UsuarioGateway {

    Usuario guardarUsuario(Usuario usuario);
    void eliminarUsuario (Long id);
    Usuario buscarUsuarioPorId (Long id);
    Usuario actualizarUsuario (Usuario usuario);
    List<Usuario> buscarUsuarios();
    Usuario buscarUsuarioPorEmail(String email);

    PageModel<Usuario> obtenerTodos(int page, int size);

}
