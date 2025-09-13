package com.komatsu.service;

import com.komatsu.dto.ResponseGenericDTO;

public interface OrdenServiceService {

    ResponseGenericDTO list(int page, int size);

}
