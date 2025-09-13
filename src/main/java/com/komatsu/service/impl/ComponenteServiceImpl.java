package com.komatsu.service.impl;

import com.komatsu.dto.ResponseGenericDTO;
import com.komatsu.model.Componente;
import com.komatsu.model.Usuario;
import com.komatsu.repository.ComponenteRepository;
import com.komatsu.service.ComponenteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class ComponenteServiceImpl implements ComponenteService {

    @Autowired
    private ComponenteRepository componenteRepository;

    public ResponseGenericDTO list(int page, int size){

        if (page < 0) page = 0;
        if (size <= 0) size = 10;

        Pageable pageable = PageRequest.of(page, size);
        Page<Componente> componentes = componenteRepository.findAll(pageable);

        return new ResponseGenericDTO(
                componentes,
                true,
                "Listado obtenido correctamente",
                HttpStatus.OK
        );

    }


}
