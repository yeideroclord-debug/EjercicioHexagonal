package com.sena.examenes_app.application.port.out;

import com.sena.examenes_app.domain.model.Usuario;

import java.util.Optional;

public interface TokenPort {

    String generar(Usuario usuario);

    Optional<String> validarYObtenerUsername(String token);
}
