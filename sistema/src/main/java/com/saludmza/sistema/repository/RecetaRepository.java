package com.saludmza.sistema.repository;

import com.saludmza.sistema.model.Receta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RecetaRepository extends JpaRepository<Receta, Long> {
    List<Receta> findByIdUsuario(Long idUsuario);
}