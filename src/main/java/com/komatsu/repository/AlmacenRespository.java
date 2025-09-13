package com.komatsu.repository;

import com.komatsu.model.Almacen;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlmacenRespository extends JpaRepository<Almacen, Long> {
}
