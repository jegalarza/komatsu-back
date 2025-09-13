package com.komatsu.service;

import com.komatsu.dto.ResponseGenericDTO;
import com.komatsu.model.Usuario;

import java.util.Optional;

public interface UsuarioService {

    ResponseGenericDTO list(int page, int size);
    Optional<Usuario> listPorId(Long id);
    Optional<Usuario> edit(Usuario usaurio, Long id);
}
