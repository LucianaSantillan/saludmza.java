package com.saludmza.sistema.repository;

import com.saludmza.sistema.model.Turno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TurnoRepository extends JpaRepository<Turno, Long> {
    List<Turno> findByIdUsuario(Long idUsuario); // Busca todos los turnos de un paciente
}