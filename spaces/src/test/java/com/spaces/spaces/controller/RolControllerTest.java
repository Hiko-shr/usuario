package com.spaces.spaces.controller;

import com.spaces.spaces.model.Rol;
import com.spaces.spaces.service.RolService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.JsonProcessingException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(RolController.class)
class RolControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private RolService rolService;

    @MockitoBean
    private com.spaces.spaces.repository.RolRepository rolRepository;

    @MockitoBean
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() throws JsonProcessingException {
        ObjectMapper realMapper = new ObjectMapper();
        Mockito.when(objectMapper.writeValueAsString(Mockito.any()))
                .thenAnswer(invocation -> realMapper.writeValueAsString(invocation.getArgument(0)));
    }

    @Test
    void testCrearRol() throws Exception {
        Rol inputRol = new Rol(null, "ADMIN");
        Rol savedRol = new Rol(1L, "ADMIN");

        Mockito.when(rolService.crearRol(Mockito.any(Rol.class))).thenReturn(savedRol);

        mockMvc.perform(post("/api/v1/roles")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(inputRol)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id_rol").value(1L))
                .andExpect(jsonPath("$.name_rol").value("ADMIN"));
    }

    @Test
    void testCrearRolExitoso() throws Exception {
        Rol inputRol = new Rol(null, "USER");
        Rol savedRol = new Rol(2L, "USER");

        Mockito.when(rolService.crearRol(Mockito.any(Rol.class))).thenReturn(savedRol);

        mockMvc.perform(post("/api/v1/roles")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(inputRol)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id_rol").value(2L))
                .andExpect(jsonPath("$.name_rol").value("USER"));
    }
}