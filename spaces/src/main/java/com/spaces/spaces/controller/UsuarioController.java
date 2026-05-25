package com.spaces.spaces.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.spaces.spaces.model.Usuario;
import com.spaces.spaces.service.UsuarioService;

@RestController
@RequestMapping("api/v1/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping
    public Usuario postMethodName(@jakarta.validation.Valid @RequestBody Usuario usuario) { 
        return usuarioService.crearUsuario(usuario);
    }      
    
    

    @GetMapping("{id}")
    public Usuario obtenerPorId(@PathVariable Long id) {
        return usuarioService.obtenerUsuarioPorId(id); 
    }

    @GetMapping
    public List<Usuario> getMethodName() {
        return usuarioService.listarUsuarios();
    }

    @DeleteMapping("{id}")
    public void deleteMethodName(@PathVariable Long id) {
        usuarioService.eliminarUsuario(id);
    }

    @PutMapping("{id}")
    public Usuario PutUsuario(@PathVariable Long id, @RequestBody Usuario usuario) {
        return usuarioService.modificarUsuario(id, usuario);
    }

}