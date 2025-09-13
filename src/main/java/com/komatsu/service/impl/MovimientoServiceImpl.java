package com.komatsu.service.impl;

import com.komatsu.dto.ResponseGenericDTO;
import com.komatsu.model.Movimiento;
import com.komatsu.model.Usuario;
import com.komatsu.repository.MovimientoRepository;
import com.komatsu.repository.UsuarioRepository;
import com.komatsu.service.MovimientoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class MovimientoServiceImpl implements MovimientoService {

    @Autowired
    private MovimientoRepository movimientoRepository;

    @Override
    public ResponseGenericDTO list(int page, int size) {

        if (page < 0) page = 0;
        if (size <= 0) size = 10;

        Pageable pageable = PageRequest.of(page, size);
        Page<Movimiento> movimientos = movimientoRepository.findAll(pageable);

        return new ResponseGenericDTO(
                movimientos,
                true,
                "Listado obtenido correctamente",
                HttpStatus.OK
        );
    }

}
