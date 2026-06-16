package com.saludmza.sistema.controller;

import com.saludmza.sistema.model.Usuario;
import com.saludmza.sistema.repository.UsuarioRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MisDatosController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    // 1. Mostrar los datos actuales (Lo que ya teníamos)
    @GetMapping("/misdatos")
    public String mostrarMisDatos(HttpSession session, Model model) {
        Long idUsuario = (Long) session.getAttribute("id_usuario");
        if (idUsuario == null) {
            return "redirect:/login"; 
        }

        Usuario usuario = usuarioRepository.findById(idUsuario).orElse(null);
        if (usuario == null) {
            return "redirect:/login";
        }

        model.addAttribute("usuario", usuario);
        return "misdatos";
    }

    // 2. NUEVA LÓGICA: Procesar la actualización de los datos
    @PostMapping("/actualizar_datos")
    public String actualizarDatos(@RequestParam("dni") String dni,
                                  @RequestParam("email") String email,
                                  HttpSession session,
                                  Model model) {
        
        // Buscamos quién está logueado
        Long idUsuario = (Long) session.getAttribute("id_usuario");
        if (idUsuario == null) return "redirect:/login";

        // Traemos su registro de la base de datos
        Usuario usuarioActual = usuarioRepository.findById(idUsuario).orElse(null);
        
        if (usuarioActual != null) {
            // Le pisamos los datos viejos con los nuevos que escribió en la pantalla
            usuarioActual.setDni(dni);
            usuarioActual.setEmail(email);
            
            // Al hacer save() sobre un usuario que ya tiene ID, Spring Boot hace un UPDATE automático
            usuarioRepository.save(usuarioActual);
            
            // Le mandamos un mensaje de éxito a la pantalla
            model.addAttribute("mensaje_exito", "¡Tus datos se actualizaron correctamente!");
            model.addAttribute("usuario", usuarioActual);
        }

        return "misdatos";
    }
}