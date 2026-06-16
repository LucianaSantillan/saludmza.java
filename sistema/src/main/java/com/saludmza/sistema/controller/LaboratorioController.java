package com.saludmza.sistema.controller;

import com.saludmza.sistema.model.Estudio;
import com.saludmza.sistema.repository.EstudioRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

@Controller
public class LaboratorioController {

    @Autowired
    private EstudioRepository estudioRepository;

    @GetMapping("/laboratorio")
    public String mostrarLaboratorio(HttpSession session, Model model) {
        Long idUsuario = (Long) session.getAttribute("id_usuario");
        if (idUsuario == null) return "redirect:/login";

        // Busca los estudios y los manda al HTML
        List<Estudio> estudios = estudioRepository.findByIdUsuario(idUsuario);
        model.addAttribute("listaEstudios", estudios);

        return "laboratorio";
    }
}