package com.komatsu.service.impl;

import com.komatsu.dto.ResponseGenericDTO;
import com.komatsu.model.OrdenServicio;
import com.komatsu.model.Usuario;
import com.komatsu.repository.OrdenServicioRepository;
import com.komatsu.service.OrdenServiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;

@Repository
public class OrdenServiceServiceImpl implements OrdenServiceService {

    @Autowired
    private OrdenServicioRepository ordenServicioRepository;

    @Override
    public ResponseGenericDTO list(int page, int size) {

        if (page < 0) page = 0;
        if (size <= 0) size = 10;

        Pageable pageable = PageRequest.of(page, size);
        Page<OrdenServicio> ordenServicios = ordenServicioRepository.findAll(pageable);

        return new ResponseGenericDTO(
                ordenServicios,
                true,
                "Listado obtenido correctamente",
                HttpStatus.OK
        );

    }
}
