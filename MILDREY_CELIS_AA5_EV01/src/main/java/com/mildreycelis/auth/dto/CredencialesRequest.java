package com.mildreycelis.auth.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CredencialesRequest {
    @NotBlank(message = "El usuario es obligatorio")
    @Size(min = 3, max = 60, message = "El usuario debe tener entre 3 y 60 caracteres")
    private String usuario;

    @NotBlank(message = "La contraseña es obligatoria")
    @Size(min = 6, max = 100, message = "La contraseña debe tener al menos 6 caracteres")
    private String contrasena;

    public String getUsuario() { return usuario; }
    public String getContrasena() { return contrasena; }
    public void setUsuario(String usuario) { this.usuario = usuario; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }
}
