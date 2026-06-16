package com.saludmza.sistema.model;

import jakarta.persistence.*;

@Entity
public class Estudio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEstudio;
    
    private Long idUsuario;
    private String nombreEstudio;
    private String fecha;
    private String estado; // Ej: "Listo" o "En proceso"

    // IMPORTANTE: Genera los Getters y Setters con VS Code.
}