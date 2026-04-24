package com.incol.iniciosesion;

import com.incol.iniciosesion.Entity.UsuarioEntity;
import com.incol.iniciosesion.Service.UsuarioService;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class InicioSesionApplication {

    public static void main(String[] args) {
        SpringApplication.run(InicioSesionApplication.class, args);
    }

    @Bean
    public CommandLineRunner init(UsuarioService service){
        return args -> {
            service.guardarUsuario(new UsuarioEntity("admin", "1234"));
            service.guardarUsuario(new UsuarioEntity("Pedro", "9876"));
            service.guardarUsuario(new UsuarioEntity("Fernan", "5678"));
        };
    }

}
