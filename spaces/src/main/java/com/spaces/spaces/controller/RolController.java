package com.spaces.spaces.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.spaces.spaces.model.Rol;
import com.spaces.spaces.service.RolService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/v1/roles") 
@RequiredArgsConstructor
public class RolController {

    private final RolService rolService;

    @PostMapping
    public Rol postRol(@RequestBody Rol rol) {
        return rolService.crearRol(rol);
    }
}