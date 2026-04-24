package com.incol.iniciosesion.Repository;

import com.incol.iniciosesion.Entity.UsuarioEntity;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UsuarioRepository {

    private List<UsuarioEntity> usuarios = new ArrayList<>();

    public void guardarUsuario(UsuarioEntity usuario){
        usuarios.add(usuario);
    }

    public String iniciarSesion(UsuarioEntity usuario) {
        // 1. Log para ver qué llega de React
        System.out.println(">>> Intentando entrar con: '" + usuario.getUsername() + "'");

        for (UsuarioEntity user : usuarios) {
            // 2. Log para ver qué hay guardado en la lista
            System.out.println(">>> Comparando contra usuario guardado: '" + user.getUsername() + "'");

            if (user.getUsername() != null && user.getUsername().equals(usuario.getUsername()) &&
                    user.getPassword() != null && user.getPassword().equals(usuario.getPassword())) {
                return "Ingreso exitoso";
            }
        }
        return "Usuario o contraseña incorrectos";
    }

    public List<UsuarioEntity> obtenerUsuarios() {
        return usuarios;
    }

    public UsuarioEntity buscarPorUsername(String username){
        for (UsuarioEntity user : usuarios) {
            if (user.getUsername().equals(username)) {
                return user;
            }
        }
        return null;
    }
}
