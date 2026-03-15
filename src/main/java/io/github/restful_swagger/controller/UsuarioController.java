/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package io.github.restful_swagger.controller;

import java.net.URI;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.github.restful_swagger.dto.request.UsuarioCreateRequest;
import io.github.restful_swagger.dto.response.UsuarioResponse;
import io.github.restful_swagger.model.Usuario;
import io.github.restful_swagger.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

/**
 *
 * @author usuario
 */
@RestController
@RequestMapping(value = "/usuarios")
@Tag(name = "usuarios", description = "Operações de usuários")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    @Operation(summary = "Cria novos usuários", description = "adicionar novos usuários ao banco de dados")
    public ResponseEntity<Void> createUsuario(@Valid @RequestBody UsuarioCreateRequest request) {
        Usuario usuario = usuarioService.createUsuario(request);
        URI location = URI.create("/usuarios/" + usuario.getId());
        return ResponseEntity.created(location).build();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Show usuários", description = "Mostra as informações de um usuário encontrado por id")
    public ResponseEntity<UsuarioResponse> readUsuario(@PathVariable() Long id) {
        UsuarioResponse response = UsuarioResponse.fromEntity(usuarioService.getUsuarioById(id));
        return ResponseEntity.ok(response);
    }

    @GetMapping
    @Operation(summary = "Lista todos os usuários", description = "Lista todos os usuários cadastrados")
    public ResponseEntity<Page<UsuarioResponse>> listUsuarios(@PageableDefault(size = 15) Pageable pageable) {
        Page<UsuarioResponse> page = usuarioService.getUsuarios(pageable);
        return ResponseEntity.ok(page);
    }

}
