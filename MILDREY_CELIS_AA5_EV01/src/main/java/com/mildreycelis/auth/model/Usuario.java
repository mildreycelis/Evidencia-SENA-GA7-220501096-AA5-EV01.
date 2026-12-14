package com.mildreycelis.auth.model;

import jakarta.persistence.*;

@Entity
@Table(name = "usuarios")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 60)
    private String usuario;

    // Se almacena el hash de la contraseña, nunca la contraseña original.
    @Column(name = "contrasena_hash", nullable = false)
    private String contrasenaHash;

    public Usuario() {}

    public Usuario(String usuario, String contrasenaHash) {
        this.usuario = usuario;
        this.contrasenaHash = contrasenaHash;
    }

    public Long getId() { return id; }
    public String getUsuario() { return usuario; }
    public String getContrasenaHash() { return contrasenaHash; }
    public void setId(Long id) { this.id = id; }
    public void setUsuario(String usuario) { this.usuario = usuario; }
    public void setContrasenaHash(String contrasenaHash) { this.contrasenaHash = contrasenaHash; }
}
