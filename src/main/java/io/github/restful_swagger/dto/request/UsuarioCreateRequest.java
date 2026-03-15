/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package io.github.restful_swagger.dto.request;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 *
 * @author usuario
 */
public record UsuarioCreateRequest(
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
        @Schema(description = "Data de nascimento do novo usuário", example = "01/12/2000")
        @NotNull(message = "A data de nascimento não estar vazia")
        LocalDate dataNascimento,
        @Schema(description = "Nome completo do novo usuário", example = "Mathias Silva")
        @NotBlank(message = "O nome não pode estar vazio")
        @Size(min = 3, message = "O tamanho mínimo é de 3 letras")
        String nome
        ) {

}
