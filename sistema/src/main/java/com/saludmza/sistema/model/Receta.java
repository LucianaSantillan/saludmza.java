package com.saludmza.sistema.model;

import jakarta.persistence.*;

@Entity
public class Receta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idReceta;
    
    private Long idUsuario;
    private String medicamento;
    private String indicaciones;
    private String medico;
    private String estado; // Ej: "Vigente" o "Prolongado"

    // IMPORTANTE: Genera los Getters y Setters con VS Code.
}