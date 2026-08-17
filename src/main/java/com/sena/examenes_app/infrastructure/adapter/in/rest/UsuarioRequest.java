package com.sena.examenes_app.infrastructure.adapter.in.rest;

public record UsuarioRequest(
        String username,
        String email,
        String password
) {
}
