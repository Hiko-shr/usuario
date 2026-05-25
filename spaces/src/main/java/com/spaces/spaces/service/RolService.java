package com.spaces.spaces.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.spaces.spaces.model.Rol;
import com.spaces.spaces.repository.RolRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RolService {

    private final RolRepository rolRepository;

    @Transactional
    public Rol crearRol(Rol rol){
        return rolRepository.save(rol);
    }
}