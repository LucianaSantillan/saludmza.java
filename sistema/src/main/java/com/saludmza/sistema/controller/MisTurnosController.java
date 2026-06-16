package com.saludmza.sistema.controller;

import com.saludmza.sistema.model.Turno;
import com.saludmza.sistema.repository.TurnoRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;

@Controller
public class MisTurnosController {

    @Autowired
    private TurnoRepository turnoRepository;

    @GetMapping("/mis-turnos")
    public String mostrarMisTurnos(HttpSession session, Model model) {
        Long idUsuario = (Long) session.getAttribute("id_usuario");
        if (idUsuario == null) return "redirect:/login";

        // Busca los turnos en la base de datos y los envía a tu HTML
        List<Turno> turnos = turnoRepository.findByIdUsuario(idUsuario);
        model.addAttribute("listaTurnos", turnos);

        return "misturnos";
    }

    // Funcionalidad extra: Botón de Cancelar Turno
    @PostMapping("/cancelar_turno")
    public String cancelarTurno(@RequestParam("idTurno") Long idTurno) {
        turnoRepository.deleteById(idTurno);
        return "redirect:/mis-turnos";
    }
}