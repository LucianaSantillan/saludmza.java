package com.saludmza.sistema.controller;

import com.saludmza.sistema.model.Usuario;
import com.saludmza.sistema.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class RegistroController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    // 1. Mostrar la pantalla web de registro
    @GetMapping("/registro")
    public String mostrarRegistro() {
        return "registro";
    }

    // 2. Procesar los datos cuando el usuario hace clic en "Registrarse"
    @PostMapping("/guardar_registro")
    public String guardarRegistro(@RequestParam("dni") String dni,
                                  @RequestParam("nombre") String nombre,
                                  @RequestParam("apellido") String apellido,
                                  @RequestParam("email") String email,
                                  @RequestParam("contrasena") String contrasena,
                                  Model model) {
        
        // Verificamos si el usuario ya existe en la base de datos para no duplicarlo
        if (usuarioRepository.findByDni(dni) != null) {
            model.addAttribute("error_registro", "Este DNI ya se encuentra registrado en el sistema provincial.");
            return "registro";
        }

        // Si no existe, creamos el objeto Usuario y lo llenamos con los datos del HTML
        Usuario nuevoUsuario = new Usuario();
        nuevoUsuario.setDni(dni);
        nuevoUsuario.setNombre(nombre);
        nuevoUsuario.setApellido(apellido);
        nuevoUsuario.setEmail(email);
        nuevoUsuario.setContrasenia(contrasena);

        // La magia de Spring Boot: esto hace el INSERT INTO automático en la tabla
        usuarioRepository.save(nuevoUsuario);

        // Lo redirigimos al login para que inicie sesión por primera vez
        return "redirect:/login"; 
    }
}