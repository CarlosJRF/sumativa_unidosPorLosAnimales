package com.veterinaria.unidosPorLosAnimales.controller;

import com.veterinaria.unidosPorLosAnimales.model.Mascota;
import com.veterinaria.unidosPorLosAnimales.repository.MascotaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class MascotaController {

    @Autowired
    private MascotaRepository mascotaRepository;

    // ==========================================
    // RUTAS PÚBLICAS (No requieren Token)
    // ==========================================

    // Ver catálogo completo
    @GetMapping("/public/mascotas")
    public List<Mascota> obtenerMascotas() {
        return mascotaRepository.findAll();
    }

    // Buscar mascotas por criterios (ej: /api/public/mascotas/buscar?especie=Perro)
    @GetMapping("/public/mascotas/buscar")
    public List<Mascota> buscarMascotas(@RequestParam(required = false) String especie,
                                        @RequestParam(required = false) String ubicacion) {
        List<Mascota> todas = mascotaRepository.findAll();
        
        // Filtramos la lista según lo que el usuario envíe
        return todas.stream()
                .filter(m -> especie == null || m.getEspecie().equalsIgnoreCase(especie))
                .filter(m -> ubicacion == null || m.getUbicacion().equalsIgnoreCase(ubicacion))
                .collect(Collectors.toList());
    }

    // ==========================================
    // RUTAS PRIVADAS (Requieren Token JWT)
    // ==========================================

    // Agregar una nueva mascota
    @PostMapping("/mascotas")
    public Mascota agregarMascota(@RequestBody Mascota mascota) {
        return mascotaRepository.save(mascota);
    }

    // Editar una mascota existente
    @PutMapping("/mascotas/{id}")
    public ResponseEntity<Mascota> editarMascota(@PathVariable Long id, @RequestBody Mascota mascotaDetalles) {
        Optional<Mascota> mascotaOp = mascotaRepository.findById(id);
        
        if (mascotaOp.isPresent()) {
            Mascota mascota = mascotaOp.get();
            mascota.setNombre(mascotaDetalles.getNombre());
            mascota.setEspecie(mascotaDetalles.getEspecie());
            mascota.setRaza(mascotaDetalles.getRaza());
            mascota.setEdad(mascotaDetalles.getEdad());
            mascota.setGenero(mascotaDetalles.getGenero());
            mascota.setUbicacion(mascotaDetalles.getUbicacion());
            mascota.setEstadoAdopcion(mascotaDetalles.getEstadoAdopcion());
            mascota.setFotoUrl(mascotaDetalles.getFotoUrl());
            
            return ResponseEntity.ok(mascotaRepository.save(mascota));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Eliminar una mascota
    @DeleteMapping("/mascotas/{id}")
    public ResponseEntity<Void> eliminarMascota(@PathVariable Long id) {
        if (mascotaRepository.existsById(id)) {
            mascotaRepository.deleteById(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}