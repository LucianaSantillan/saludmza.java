package com.saludmza.sistema.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class InicioController {

    @GetMapping("/inicio")
    public String mostrarInicio(HttpSession session, Model model) {
        // 1. Capa de Seguridad: Verificamos si existe la variable de sesión
        if (session.getAttribute("usuario_conectado") == null) {
            return "redirect:/login"; // Si no está logueado, lo pateamos al login
        }

        // 2. Recuperamos el nombre del usuario de la sesión
        String nombreUsuario = (String) session.getAttribute("nombre_usuario");
        
        // 3. Pasamos el nombre a la vista HTML para poder saludarlo
        model.addAttribute("nombre_usuario", nombreUsuario);

        // 4. Retornamos el archivo inicio.html
        return "inicio"; 
    }
}