package org.vhalonzo.webapp.store.repositories;

import org.vhalonzo.webapp.store.models.Usuario;

import java.sql.SQLException;
import java.util.List;

public interface UsuarioRepository extends Repository<Usuario>{

    Usuario porUsername(String username) throws SQLException;
    List<Usuario> listar() throws SQLException;
    void guardar(Usuario usuario) throws SQLException;
    void eliminar(Long id) throws SQLException;
    Usuario porId(Long id) throws SQLException;

}
