package com.komatsu.controller;

import com.komatsu.dto.ResponseGenericDTO;
import com.komatsu.model.Usuario;
import com.komatsu.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping
    public ResponseEntity<ResponseGenericDTO> list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        ResponseGenericDTO resp = usuarioService.list(page, size);
        return new ResponseEntity<>(resp, resp.getStatus());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> listPorId(
            @PathVariable Long id
    ){
        return ResponseEntity.ok().body(usuarioService.listPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> editar(
            @RequestBody Usuario usuario,
            @PathVariable Long id){
        return ResponseEntity.ok().body(usuarioService.edit(usuario,id));
    }




}
