package com.komatsu.service.impl;

import com.komatsu.dto.ResponseGenericDTO;
import com.komatsu.model.Usuario;
import com.komatsu.repository.UsuarioRepository;
import com.komatsu.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;


    @Override
    public ResponseGenericDTO list(int page, int size) {

        if (page < 0) page = 0;
        if (size <= 0) size = 10;

        Pageable pageable = PageRequest.of(page, size);
        Page<Usuario> usuarios = usuarioRepository.findAll(pageable);

        return new ResponseGenericDTO(
                usuarios,
                true,
                "Listado obtenido correctamente",
                HttpStatus.OK
        );
    }

    @Override
    public Optional<Usuario> listPorId(Long id) {
        return usuarioRepository.findById(id);
    }

    @Override
    public Optional<Usuario> edit(Usuario usuario, Long id) {
        Timestamp timestamp = Timestamp.valueOf(LocalDateTime.now());
        Optional<Usuario> usuarioExiste = usuarioRepository.findById(id);
        if( usuarioExiste.isPresent() ){
            Usuario usu = usuarioExiste.get();
            usu.setNombre(usuario.getNombre());
            usu.setCorreo(usuario.getCorreo());
            usu.setRol(usuario.getRol());
            usu.setFechaRegistro(timestamp);

            usuarioRepository.save(usu);
        }
        return usuarioRepository.findById(id);
    }

}
