package com.sena.examenes_app.application.port.in;

import com.sena.examenes_app.domain.model.Usuario;

import java.util.List;
import java.util.Optional;

public interface UsuarioUseCase {

    Usuario registrar(String username, String email, String password);

    Usuario asignarRol(String username, String nombreRol);

    Optional<Usuario> buscarPorUsername(String username);

    List<Usuario> listarActivos();
}
