package com.saludmza.sistema.model;

import jakarta.persistence.*;

@Entity
public class Turno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idTurno;
    
    private Long idUsuario; // Vinculado a la persona logueada
    private String especialidad;
    private String medico;
    private String fechaHora; // Ej: "20 de Junio, 10:00 AM"
    private String estado; // Ej: "Confirmado"

    
    // IMPORTANTE: En VS Code haz clic derecho -> Source Action -> Generate Getters and Setters para todas las variables.
}