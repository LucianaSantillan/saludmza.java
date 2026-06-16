package com.saludmza.sistema.model;

// Importaciones necesarias para JPA
import jakarta.persistence.*;

//Representa la estructura de la tabla USUARIO en la base de datos
@Entity
//Vincula esta clase con la tabla USUARIO en la base de datos
@Table(name = "USUARIO")
//Declarar clase Usuario
public class Usuario {
    //atributo idUsuario es la clave primaria de la tabla USUARIO, se genera automáticamente con estrategia IDENTITY
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Long idUsuario;
    //atributo dni es único y no puede ser nulo, representa el número de documento del usuario
    @Column(name = "DNI", nullable = false, unique = true)
    private String dni;

    @Column(name = "Nombre", nullable = false)
    private String nombre;

    @Column(name = "Apellido", nullable = false)
    private String apellido;

    @Column(name = "Email", nullable = false, unique = true)
    private String email;

    @Column(name = "Telefono")
    private String telefono;

    @Column(name = "Rango_edad")
    private String rangoEdad;

    @Column(name = "Contrasenia", nullable = false)
    private String contrasenia;

    @Column(name = "Datos_salud", columnDefinition = "TEXT")
    private String datosSalud;

    // Constructor vacío obligatorio
    public Usuario() {}

    // --- Getters y Setters ---
    public Long getIdUsuario() { return idUsuario; }
    public void setIdUsuario(Long idUsuario) { this.idUsuario = idUsuario; }

    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getRangoEdad() { return rangoEdad; }
    public void setRangoEdad(String rangoEdad) { this.rangoEdad = rangoEdad; }

    public String getContrasenia() { return contrasenia; }
    public void setContrasenia(String contrasenia) { this.contrasenia = contrasenia; }

    public String getDatosSalud() { return datosSalud; }
    public void setDatosSalud(String datosSalud) { this.datosSalud = datosSalud; }
}