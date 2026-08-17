package com.sena.examenes_app.infrastructure.adapter.in.rest;

import com.sena.examenes_app.application.port.in.RolUseCase;
import com.sena.examenes_app.domain.model.Rol;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")

public class RolController {

    private final RolUseCase rolUseCase;

    public RolController(
            RolUseCase rolUseCase) {

        this.rolUseCase = rolUseCase;
    }

    @PostMapping
    public ResponseEntity<RolResponse> crear(
            @RequestBody RolRequest request) {

        Rol rol =
                rolUseCase.crear(
                        request.nombre(),
                        request.descripcion()
                );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(RolResponse.desde(rol));
    }

    @GetMapping
    public List<RolResponse> listarTodos() {

        return rolUseCase
                .listarTodos()
                .stream()
                .map(RolResponse::desde)
                .toList();
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<String> manejarDuplicado(
            IllegalStateException e) {

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(e.getMessage());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> manejarDatosInvalidos(
            IllegalArgumentException e) {

        return ResponseEntity
                .badRequest()
                .body(e.getMessage());
    }
}