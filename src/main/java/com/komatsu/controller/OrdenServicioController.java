package com.komatsu.controller;

import com.komatsu.dto.ResponseGenericDTO;
import com.komatsu.service.OrdenServiceService;
import com.komatsu.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/ordenServicio")
@CrossOrigin(origins = "*")
public class OrdenServicioController {

    @Autowired
    private OrdenServiceService ordenServiceService;

    @GetMapping
    public ResponseEntity<ResponseGenericDTO> list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        ResponseGenericDTO resp = ordenServiceService.list(page, size);
        return new ResponseEntity<>(resp, resp.getStatus());
    }

}
