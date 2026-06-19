package com.spaces.spaces.controller;

import com.spaces.spaces.model.Rol;
import com.spaces.spaces.model.Usuario;
import com.spaces.spaces.service.UsuarioService;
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

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UsuarioController.class)
class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UsuarioService usuarioService;

   
    @MockitoBean
    private com.spaces.spaces.repository.UsuarioRepository usuarioRepository;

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
    void testListarUsuarios() throws Exception {
        Rol rol = new Rol(1L, "USER");
        Usuario usuario = new Usuario(1L, "Carlos", "carlos@test.com", "pwd", null, rol);
        Mockito.when(usuarioService.listarUsuarios()).thenReturn(List.of(usuario));

        mockMvc.perform(get("/api/v1/usuarios"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nombre").value("Carlos"));
    }

    @Test
    void testObtenerPorId() throws Exception {
        Rol rol = new Rol(1L, "USER");
        Usuario mockUsuario = new Usuario(1L, "Carlos", "carlos@test.com", "pwd", null, rol);
        Mockito.when(usuarioService.obtenerUsuarioPorId(1L)).thenReturn(mockUsuario);

        mockMvc.perform(get("/api/v1/usuarios/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Carlos"));
    }

    @Test
    void testCrearUsuario() throws Exception {
        Rol rol = new Rol(1L, "USER");
        Usuario inputUsuario = new Usuario(null, "Carlos", "carlos@test.com", "pwd", null, rol);
        Usuario savedUsuario = new Usuario(1L, "Carlos", "carlos@test.com", "pwd", null, rol);

        Mockito.when(usuarioService.crearUsuario(Mockito.any(Usuario.class))).thenReturn(savedUsuario);

        mockMvc.perform(post("/api/v1/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(inputUsuario)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L));
    }

    @Test
    void testModificarUsuario() throws Exception {
        Rol rol = new Rol(1L, "USER");
        Usuario inputUsuario = new Usuario(null, "Carlos Modificado", "carlos@test.com", "pwd", null, rol);
        Usuario updatedUsuario = new Usuario(1L, "Carlos Modificado", "carlos@test.com", "pwd", null, rol);

        Mockito.when(usuarioService.modificarUsuario(Mockito.eq(1L), Mockito.any(Usuario.class))).thenReturn(updatedUsuario);

        mockMvc.perform(put("/api/v1/usuarios/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(inputUsuario)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Carlos Modificado"));
    }

    @Test
    void testEliminarUsuario() throws Exception {
        Mockito.doNothing().when(usuarioService).eliminarUsuario(1L);

        mockMvc.perform(delete("/api/v1/usuarios/1"))
                .andExpect(status().isOk());
    }

    @Test
    void testManejoErroresNegocioException() throws Exception {
        Rol rol = new Rol(1L, "USER");
        Usuario inputUsuario = new Usuario(null, "", "carlos@test.com", "pwd", null, rol);

        Mockito.when(usuarioService.crearUsuario(Mockito.any(Usuario.class)))
                .thenThrow(new RuntimeException("El nombre es obligatorio y no puede estar vacío."));

        mockMvc.perform(post("/api/v1/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(inputUsuario)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("El nombre es obligatorio y no puede estar vacío."));
    }
}