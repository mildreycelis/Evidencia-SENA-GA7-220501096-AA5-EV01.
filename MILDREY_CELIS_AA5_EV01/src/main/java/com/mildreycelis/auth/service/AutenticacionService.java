package com.mildreycelis.auth.service;

import com.mildreycelis.auth.dto.CredencialesRequest;
import com.mildreycelis.auth.model.Usuario;
import com.mildreycelis.auth.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AutenticacionService {
    private final UsuarioRepository repositorio;
    private final PasswordEncoder codificador;

    public AutenticacionService(UsuarioRepository repositorio, PasswordEncoder codificador) {
        this.repositorio = repositorio;
        this.codificador = codificador;
    }

    public String registrar(CredencialesRequest datos) {
        if (repositorio.existsByUsuario(datos.getUsuario())) {
            throw new IllegalArgumentException("El usuario ya se encuentra registrado");
        }
        // La contraseña se cifra antes de persistir el registro.
        String hash = codificador.encode(datos.getContrasena());
        repositorio.save(new Usuario(datos.getUsuario(), hash));
        return "Registro realizado satisfactoriamente";
    }

    public String iniciarSesion(CredencialesRequest datos) {
        Usuario encontrado = repositorio.findByUsuario(datos.getUsuario())
                .orElseThrow(() -> new IllegalArgumentException("Error en la autenticación"));
        // BCrypt compara la contraseña recibida con el hash almacenado.
        if (!codificador.matches(datos.getContrasena(), encontrado.getContrasenaHash())) {
            throw new IllegalArgumentException("Error en la autenticación");
        }
        return "Autenticación satisfactoria";
    }
}
