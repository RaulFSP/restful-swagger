/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package io.github.restful_swagger.dto.response;

import io.github.restful_swagger.model.Usuario;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 *
 * @author usuario
 */
public record UsuarioResponse(
        @Schema(description = "Id do usuário", example = "1")
        Long id,
        @Schema(description = "Idade do usuário", example = "14")
        Integer idade,
        @Schema(description = "Nome completo do usuário", example = "Mathias")
        String nome) {

    public static UsuarioResponse fromEntity(Usuario usuario) {
        return new UsuarioResponse(
                usuario.getId(), usuario.getIdade(), usuario.getNome());
    }
}
