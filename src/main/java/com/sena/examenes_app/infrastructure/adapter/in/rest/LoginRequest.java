package com.sena.examenes_app.infrastructure.adapter.in.rest;

public record LoginRequest(
        String username,
        String password
) {
}
