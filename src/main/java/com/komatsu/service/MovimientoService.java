package com.komatsu.service;

import com.komatsu.dto.ResponseGenericDTO;

public interface MovimientoService {

    ResponseGenericDTO list(int page, int size);

}
