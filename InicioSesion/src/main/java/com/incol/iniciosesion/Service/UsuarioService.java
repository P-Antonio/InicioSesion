package com.incol.iniciosesion.Service;

import com.incol.iniciosesion.Entity.UsuarioEntity;
import com.incol.iniciosesion.Repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public void guardarUsuario(UsuarioEntity usuario){
        usuarioRepository.guardarUsuario(usuario);
    }

    public String iniciarSesion(UsuarioEntity usuario){
        return usuarioRepository.iniciarSesion(usuario);
    }

    public List<UsuarioEntity> obtenerUsuarios() {
        return usuarioRepository.obtenerUsuarios();
    }
}
