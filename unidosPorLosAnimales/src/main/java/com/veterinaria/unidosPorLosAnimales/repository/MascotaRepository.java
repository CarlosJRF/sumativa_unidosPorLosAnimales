package com.veterinaria.unidosPorLosAnimales.repository;

import com.veterinaria.unidosPorLosAnimales.model.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MascotaRepository extends JpaRepository<Mascota, Long> {
    
}