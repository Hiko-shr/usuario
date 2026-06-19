package com.spaces.spaces.service;

import com.spaces.spaces.model.Rol;
import com.spaces.spaces.model.Usuario;
import com.spaces.spaces.repository.RolRepository;
import com.spaces.spaces.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private RolRepository rolRepository;

    @InjectMocks
    private UsuarioService usuarioService;

    @Test
    void testObtenerUsuarioPorId() {
        Usuario usuario = new Usuario();
        usuario.setId(1L);
        Mockito.when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        
        Usuario resultado = usuarioService.obtenerUsuarioPorId(1L);
        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
    }

    @Test
    void testListarUsuarios() {
        Mockito.when(usuarioRepository.findAll()).thenReturn(List.of(new Usuario()));
        List<Usuario> resultado = usuarioService.listarUsuarios();
        assertFalse(resultado.isEmpty());
    }

    @Test
    void testEliminarUsuario() {
        assertDoesNotThrow(() -> usuarioService.eliminarUsuario(1L));
        Mockito.verify(usuarioRepository, Mockito.times(1)).deleteById(1L);
    }

    @Test
    void testCrearUsuarioExitoso() {
        Rol rol = new Rol(1L, "USER");
        Usuario usuario = new Usuario(null, "Juan", "juan@test.com", "123", null, rol);

        Mockito.when(rolRepository.findById(1L)).thenReturn(Optional.of(rol));
        Mockito.when(usuarioRepository.save(Mockito.any(Usuario.class))).thenReturn(usuario);

        Usuario guardado = usuarioService.crearUsuario(usuario);
        assertNotNull(guardado);
    }

    @Test
    void testCrearUsuarioValidaciones() {

        assertThrows(RuntimeException.class, () -> usuarioService.crearUsuario(new Usuario(null, "", "a@a.com", "123", null, new Rol())));
        assertThrows(RuntimeException.class, () -> usuarioService.crearUsuario(new Usuario(null, null, "a@a.com", "123", null, new Rol())));

        assertThrows(RuntimeException.class, () -> usuarioService.crearUsuario(new Usuario(null, "Juan", "", "123", null, new Rol())));
        assertThrows(RuntimeException.class, () -> usuarioService.crearUsuario(new Usuario(null, "Juan", null, "123", null, new Rol())));
        assertThrows(RuntimeException.class, () -> usuarioService.crearUsuario(new Usuario(null, "Juan", "juan.com", "123", null, new Rol())));


        assertThrows(RuntimeException.class, () -> usuarioService.crearUsuario(new Usuario(null, "Juan", "j@j.com", "  ", null, new Rol())));
        assertThrows(RuntimeException.class, () -> usuarioService.crearUsuario(new Usuario(null, "Juan", "j@j.com", null, null, new Rol())));


        assertThrows(RuntimeException.class, () -> usuarioService.crearUsuario(new Usuario(null, "Juan", "j@j.com", "123", null, null)));
        assertThrows(RuntimeException.class, () -> usuarioService.crearUsuario(new Usuario(null, "Juan", "j@j.com", "123", null, new Rol(null, "USER"))));

        Rol rolInexistente = new Rol(99L, "FAKE");
        Usuario u6 = new Usuario(null, "Juan", "j@j.com", "123", null, rolInexistente);
        Mockito.when(rolRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> usuarioService.crearUsuario(u6));
    }

    @Test
    void testModificarUsuarioFlujos() {
        Rol rol = new Rol(1L, "USER");
        Usuario existente = new Usuario(1L, "Original", "o@o.com", "123", 10L, rol);

        Mockito.when(usuarioRepository.findById(1L)).thenReturn(Optional.of(existente));
        Mockito.when(rolRepository.findById(1L)).thenReturn(Optional.of(rol));


        Usuario modificacion = new Usuario(null, "Nuevo", "n@n.com", "456", 20L, rol);
        Usuario resultado = usuarioService.modificarUsuario(1L, modificacion);
        assertNotNull(resultado);

        // Validaciones en modificación
        assertThrows(RuntimeException.class, () -> usuarioService.modificarUsuario(1L, new Usuario(null, "", "n@n.com", "456", null, rol)));
        assertThrows(RuntimeException.class, () -> usuarioService.modificarUsuario(1L, new Usuario(null, "Ok", "mal_email", "456", null, rol)));
        assertThrows(RuntimeException.class, () -> usuarioService.modificarUsuario(1L, new Usuario(null, "Ok", "n@n.com", "", null, rol)));


        Usuario modRolFake = new Usuario(null, "Ok", "n@n.com", "123", null, new Rol(99L, "FAKE"));
        Mockito.when(rolRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> usuarioService.modificarUsuario(1L, modRolFake));
    }
}