package com.sena.examenes_app.application.port.in;

import com.sena.examenes_app.domain.model.Rol;

import java.util.List;

public interface RolUseCase {

    Rol crear(String nombre, String descripcion);

    List<Rol> listarTodos();
}