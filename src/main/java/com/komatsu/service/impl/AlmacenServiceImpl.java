package com.komatsu.service.impl;

import com.komatsu.dto.ResponseGenericDTO;
import com.komatsu.model.Almacen;
import com.komatsu.repository.AlmacenRespository;
import com.komatsu.service.AlmacenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class AlmacenServiceImpl implements AlmacenService {

    @Autowired
    private AlmacenRespository almacenRespository;

    @Override
    public ResponseGenericDTO list(int page, int size) {
        if (page < 0) page = 0;
        if (size <= 0) size = 10;

        Pageable pageable = PageRequest.of(page, size);
        Page<Almacen> almacenes = almacenRespository.findAll(pageable);

        return new ResponseGenericDTO(
                almacenes,
                true,
                "Listado obtenido correctamente",
                HttpStatus.OK
        );
    }
}
