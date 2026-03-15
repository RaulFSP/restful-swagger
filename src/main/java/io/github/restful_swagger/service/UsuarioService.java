/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package io.github.restful_swagger.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import io.github.restful_swagger.dto.request.UsuarioCreateRequest;
import io.github.restful_swagger.dto.response.UsuarioResponse;
import io.github.restful_swagger.exceptions.UsuarioNaoEncontradoException;
import io.github.restful_swagger.model.Usuario;
import io.github.restful_swagger.repository.UsuarioRepository;
import io.github.restful_swagger.util.UsuarioBuilder;

/**
 *
 * @author usuario
 */
@Service

public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario createUsuario(UsuarioCreateRequest request) {
        Usuario usuario = UsuarioBuilder.builder().nome(request.nome()).dataNascimento(request.dataNascimento()).build();
        return usuarioRepository.save(usuario);
    }

    public Usuario getUsuarioById(Long id) throws UsuarioNaoEncontradoException {
        return usuarioRepository.findById(id).orElseThrow(() -> new UsuarioNaoEncontradoException("Usuário não encontrado pelo id"));
    }

    public Page<UsuarioResponse> getUsuarios(Pageable pageable) {
        return usuarioRepository.findAll(pageable).map(UsuarioResponse::fromEntity);
    }
    // public Page<Usuario> getUsuarios(Pageable pageable) {
    //     usuarioRepository.findAll(pageable).get().forEach(System.out::println);
    //     return usuarioRepository.findAll(pageable);

    // }
}
