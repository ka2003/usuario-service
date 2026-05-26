package com.pequetouch.usuarioservice.service;

import com.pequetouch.usuarioservice.model.Usuario;
import com.pequetouch.usuarioservice.repository.UsuarioRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class UsuarioService {

    private static final Logger logger =
            LoggerFactory.getLogger(UsuarioService.class);

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public List<Usuario> listar() {
        logger.info("Listando usuarios");
        return repository.findAll();
    }

    public Usuario guardar(Usuario usuario) {
        logger.info("Guardando usuario");
        return repository.save(usuario);
    }

    public Usuario buscar(Long id) {
        logger.info("Buscando usuario");
        return repository.findById(id).orElse(null);
    }

    public void eliminar(Long id) {
        logger.info("Eliminando usuario");
        repository.deleteById(id);
    }

    public Usuario actualizar(Long id, Usuario usuario) {

    Usuario existente = repository.findById(id).orElse(null);

    if (existente != null) {

        existente.setNombre(usuario.getNombre());
        existente.setCorreo(usuario.getCorreo());
        existente.setRol(usuario.getRol());

        logger.info("Usuario actualizado");

        return repository.save(existente);
    }

    return null;
}
}