package com.veterinaria.unidosPorLosAnimales;

import com.veterinaria.unidosPorLosAnimales.model.Usuario;
import com.veterinaria.unidosPorLosAnimales.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Revisa si ya existen usuarios para no duplicarlos cada vez que reiniciamos la app
        if (usuarioRepository.count() == 0) {
            
            Usuario admin = new Usuario();
            admin.setUsername("admin1");
            admin.setPassword(passwordEncoder.encode("clave_admin1")); // Encriptamos la clave
            admin.setRol("ADMIN");
            usuarioRepository.save(admin);

            Usuario user1 = new Usuario();
            user1.setUsername("empleado1");
            user1.setPassword(passwordEncoder.encode("clave_emp1"));
            user1.setRol("USER");
            usuarioRepository.save(user1);

            Usuario user2 = new Usuario();
            user2.setUsername("empleado2");
            user2.setPassword(passwordEncoder.encode("clave_emp2"));
            user2.setRol("USER");
            usuarioRepository.save(user2);

            System.out.println("¡3 Usuarios de prueba creados exitosamente!");
        }
    }
}