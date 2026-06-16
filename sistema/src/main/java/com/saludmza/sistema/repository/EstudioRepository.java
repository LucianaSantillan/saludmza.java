package com.saludmza.sistema.repository;

import com.saludmza.sistema.model.Estudio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EstudioRepository extends JpaRepository<Estudio, Long> {
    List<Estudio> findByIdUsuario(Long idUsuario);
}