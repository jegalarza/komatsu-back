package com.komatsu.service;

import com.komatsu.dto.ResponseGenericDTO;

public interface ComponenteService {

    ResponseGenericDTO list(int page, int size);

}
