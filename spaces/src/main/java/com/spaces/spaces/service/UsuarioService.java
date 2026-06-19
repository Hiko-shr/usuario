package com.spaces.spaces.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.spaces.spaces.model.Rol;
import com.spaces.spaces.model.Usuario;
import com.spaces.spaces.repository.RolRepository;
import com.spaces.spaces.repository.UsuarioRepository;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private RolRepository rolRepository;
    
    public Usuario obtenerUsuarioPorId(Long id) {
        return usuarioRepository.findById(id).orElse(null);
    }
    
    public Usuario crearUsuario(Usuario usuario) {

        if (usuario.getNombre() == null || usuario.getNombre().trim().isEmpty()) {
            throw new RuntimeException("El nombre es obligatorio y no puede estar vacío.");
        }
        
        if (usuario.getEmail() == null || usuario.getEmail().trim().isEmpty()) {
            throw new RuntimeException("El email es obligatorio.");
        }
        
        if (!usuario.getEmail().contains("@")) {
            throw new RuntimeException("El formato del correo electrónico no es válido.");
        }
        
        if (usuario.getPassword() == null || usuario.getPassword().trim().isEmpty()) {
            throw new RuntimeException("La contraseña es obligatoria.");
        }


        if (usuario.getRol() == null || usuario.getRol().getId_rol() == null) {
            throw new RuntimeException("Debe especificar un id_rol válido.");
        }

        Long idRol = usuario.getRol().getId_rol();

        Rol rolCompleto = rolRepository.findById(idRol)
                .orElseThrow(() -> new RuntimeException("El Rol con ID " + idRol + " no existe en la base de datos."));

        usuario.setRol(rolCompleto);
        return usuarioRepository.save(usuario);
    }

    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    public void eliminarUsuario(Long id) {
        usuarioRepository.deleteById(id);
    }

    public Usuario modificarUsuario(Long id, Usuario usuario) {
        Usuario usuarioExistente = usuarioRepository.findById(id).orElse(null);

        if (usuarioExistente != null) {
            if (usuario.getNombre() == null || usuario.getNombre().trim().isEmpty()) {
                throw new RuntimeException("El nombre modificado no puede estar vacío.");
            }
            if (usuario.getEmail() == null || usuario.getEmail().trim().isEmpty() || !usuario.getEmail().contains("@")) {
                throw new RuntimeException("El email modificado no es válido.");
            }
            if (usuario.getPassword() == null || usuario.getPassword().trim().isEmpty()) {
                throw new RuntimeException("La contraseña modificada no puede estar vacía.");
            }

            usuarioExistente.setNombre(usuario.getNombre());
            usuarioExistente.setEmail(usuario.getEmail());
            usuarioExistente.setPassword(usuario.getPassword());
            usuarioExistente.setSucursal_id(usuario.getSucursal_id());

            if (usuario.getRol() != null && usuario.getRol().getId_rol() != null) {
                Long idRol = usuario.getRol().getId_rol();
                Rol rolCompleto = rolRepository.findById(idRol)
                        .orElseThrow(() -> new RuntimeException("Rol no encontrado."));
                usuarioExistente.setRol(rolCompleto);
            }
            usuarioRepository.save(usuarioExistente);
        }
        return usuarioExistente;
    }
}