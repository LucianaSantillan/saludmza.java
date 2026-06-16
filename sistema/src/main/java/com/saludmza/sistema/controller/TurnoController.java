package com.saludmza.sistema.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TurnoController {

    @GetMapping("/turnos")
    public String mostrarTurnos(HttpSession session) {
        // Verificamos que el usuario haya iniciado sesión antes de pedir un turno
        if (session.getAttribute("usuario_conectado") == null) {
            return "redirect:/login";
        }
        return "turnos";
    }
}