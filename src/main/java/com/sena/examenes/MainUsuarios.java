package com.sena.examenes;

import com.sena.examenes_app.ExamenesAppApplication;
import com.sena.examenes_app.application.port.in.UsuarioUseCase;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;

public class MainUsuarios {

    public static void main(String[] args) {

        ConfigurableApplicationContext context =
                SpringApplication.run(
                        ExamenesAppApplication.class,
                        args
                );

        UsuarioUseCase usuarioUseCase =
                context.getBean(UsuarioUseCase.class);

        usuarioUseCase.registrar(
                "cbarrientos",
                "cbarrientos@sena.edu.co",
                "clave1234"
        );

        usuarioUseCase.registrar(
                "lgomez",
                "lgomez@sena.edu.co",
                "clave1234"
        );

        try {
            usuarioUseCase.registrar(
                    "cbarrientos",
                    "otro@correo.com",
                    "clave1234"
            );
        } catch (IllegalStateException e) {
            System.out.println(
                    "Error esperado: " + e.getMessage()
            );
        }

        usuarioUseCase
                .buscarPorUsername("lgomez")
                .ifPresent(u ->
                        System.out.println(
                                "Encontrado: " + u.getEmail()
                        )
                );

        int totalActivos =
                usuarioUseCase.listarActivos().size();

        System.out.println(
                "Usuarios activos: " + totalActivos
        );

        context.close();
    }
}
