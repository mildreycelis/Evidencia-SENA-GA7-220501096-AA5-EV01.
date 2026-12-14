package com.mildreycelis.auth.repository;

import com.mildreycelis.auth.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // Busca un usuario por su nombre para validar registro e inicio de sesión.
    Optional<Usuario> findByUsuario(String usuario);
    boolean existsByUsuario(String usuario);
}
