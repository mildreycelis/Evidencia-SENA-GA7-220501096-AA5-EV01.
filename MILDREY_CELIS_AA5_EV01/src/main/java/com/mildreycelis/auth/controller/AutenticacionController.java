package com.mildreycelis.auth.controller;

import com.mildreycelis.auth.dto.CredencialesRequest;
import com.mildreycelis.auth.dto.RespuestaApi;
import com.mildreycelis.auth.service.AutenticacionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AutenticacionController {
    private final AutenticacionService servicio;

    public AutenticacionController(AutenticacionService servicio) {
        this.servicio = servicio;
    }

    // Endpoint para crear una cuenta nueva.
    @PostMapping("/registro")
    public ResponseEntity<RespuestaApi> registrar(@Valid @RequestBody CredencialesRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new RespuestaApi(servicio.registrar(datos)));
    }

    // Endpoint para validar las credenciales de un usuario existente.
    @PostMapping("/login")
    public ResponseEntity<RespuestaApi> iniciarSesion(@Valid @RequestBody CredencialesRequest datos) {
        return ResponseEntity.ok(new RespuestaApi(servicio.iniciarSesion(datos)));
    }
}
