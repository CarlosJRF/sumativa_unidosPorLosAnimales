package com.veterinaria.unidosPorLosAnimales.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {

    // Ruta para la página principal
    @GetMapping("/")
    public String index() {
        return "index"; 
    }

    // Ruta para la página de Login
    @GetMapping("/login")
    public String login() {
        return "login"; 
    }

    // Ruta para el Panel de Administración
    @GetMapping("/admin")
    public String admin() {
        return "admin"; 
    }
}