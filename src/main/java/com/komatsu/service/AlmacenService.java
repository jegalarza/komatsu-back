package com.komatsu.service;

import com.komatsu.dto.ResponseGenericDTO;

public interface AlmacenService {

    ResponseGenericDTO list(int page, int size);

}
