package com.sena.examenes_app.infrastructure.adapter.in.rest;

import com.sena.examenes_app.domain.model.Rol;

public record RolResponse(
        String nombre,
        String descripcion
) {

    public static RolResponse desde(Rol rol) {
        return new RolResponse(
                rol.getNombre(),
                rol.getDescripcion()
        );
    }
}