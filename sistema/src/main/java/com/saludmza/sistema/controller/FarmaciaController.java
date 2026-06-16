package com.saludmza.sistema.controller;

import com.saludmza.sistema.model.Receta;
import com.saludmza.sistema.repository.RecetaRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

@Controller
public class FarmaciaController {

    @Autowired
    private RecetaRepository recetaRepository;

    @GetMapping("/farmacia")
    public String mostrarFarmacia(HttpSession session, Model model) {
        Long idUsuario = (Long) session.getAttribute("id_usuario");
        if (idUsuario == null) return "redirect:/login";

        // Busca las recetas y las manda al HTML
        List<Receta> recetas = recetaRepository.findByIdUsuario(idUsuario);
        model.addAttribute("listaRecetas", recetas);

        return "farmacia";
    }
}