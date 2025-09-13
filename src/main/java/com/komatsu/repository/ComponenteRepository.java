package com.komatsu.repository;

import com.komatsu.dto.ResponseGenericDTO;
import com.komatsu.model.Componente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ComponenteRepository extends JpaRepository<Componente, Long> {
}
