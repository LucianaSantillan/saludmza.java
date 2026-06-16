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
public class LoginController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping("/login")
    public String mostrarLogin(HttpSession session) {
        if (session.getAttribute("usuario_conectado") != null) {
            return "redirect:/inicio";
        }
        return "login"; 
    }

    @PostMapping("/validar_login")
    public String validarLogin(@RequestParam("dni") String dni, 
                               @RequestParam("contrasena") String contrasena, 
                               HttpSession session, 
                               Model model) {
        
        Usuario usuario = usuarioRepository.findByDni(dni);

        if (usuario != null && usuario.getContrasenia().equals(contrasena)) {
            session.setAttribute("usuario_conectado", true);
            session.setAttribute("id_usuario", usuario.getIdUsuario());
            session.setAttribute("nombre_usuario", usuario.getNombre() + " " + usuario.getApellido());
            return "redirect:/inicio";
        } else {
            model.addAttribute("error_login", "DNI o contraseña incorrectos.");
            return "login";
        }
    }

    @GetMapping("/logout")
    public String cerrarSesion(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}