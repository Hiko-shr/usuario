package com.spaces.spaces.service;

import com.spaces.spaces.model.Rol;
import com.spaces.spaces.repository.RolRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RolServiceTest {

    @Mock
    private RolRepository rolRepository;

    @InjectMocks
    private RolService rolService;

    @Test
    void testCrearRol() {
        Rol unRol = new Rol(null, "ADMIN");
        Rol guardado = new Rol(1L, "ADMIN");

        when(rolRepository.save(unRol)).thenReturn(guardado);

        Rol resultado = rolService.crearRol(unRol);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId_rol());
        assertEquals("ADMIN", resultado.getName_rol());

        verify(rolRepository, times(1)).save(unRol);
    }
}