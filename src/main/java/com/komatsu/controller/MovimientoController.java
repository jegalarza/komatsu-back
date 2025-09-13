package com.komatsu.controller;

import com.komatsu.dto.ResponseGenericDTO;
import com.komatsu.service.MovimientoService;
import com.komatsu.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/movimientos")
@CrossOrigin(origins = "*")
public class MovimientoController {

    @Autowired
    private MovimientoService movimientoService;

    @GetMapping
    public ResponseEntity<ResponseGenericDTO> list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        ResponseGenericDTO resp = movimientoService.list(page, size);
        return new ResponseEntity<>(resp, resp.getStatus());
    }

}
