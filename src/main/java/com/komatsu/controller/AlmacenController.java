package com.komatsu.controller;

import com.komatsu.dto.ResponseGenericDTO;
import com.komatsu.service.AlmacenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/almacenes")
@CrossOrigin(origins = "*")
public class AlmacenController {

    @Autowired
    private AlmacenService almacenService;

    @GetMapping
    public ResponseEntity<ResponseGenericDTO> list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        ResponseGenericDTO resp = almacenService.list(page, size);
        return new ResponseEntity<>(resp, resp.getStatus());
    }

}
