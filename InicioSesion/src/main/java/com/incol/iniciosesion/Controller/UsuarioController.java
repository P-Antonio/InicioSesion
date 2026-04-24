package com.incol.iniciosesion.Controller;

import com.incol.iniciosesion.Entity.UsuarioEntity;
import com.incol.iniciosesion.Service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/LogIn")
@CrossOrigin(origins = "http://localhost:5173")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<String> iniciarSesion(@RequestBody UsuarioEntity usuario){
        System.out.println("Login intent: " + usuario.getUsername());
        return ResponseEntity.ok(usuarioService.iniciarSesion(usuario));
    }

    @GetMapping
    public ResponseEntity<List<UsuarioEntity>> obtenerUsuarios(){
        return ResponseEntity.ok(usuarioService.obtenerUsuarios());
    }
}
