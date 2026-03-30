package com.veterinaria.unidosPorLosAnimales.repository;

import com.veterinaria.unidosPorLosAnimales.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // Este método personalizado nos servirá para buscar al usuario cuando intente hacer login
    Optional<Usuario> findByUsername(String username);
}