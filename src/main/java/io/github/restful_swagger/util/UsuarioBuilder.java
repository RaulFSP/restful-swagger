/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package io.github.restful_swagger.util;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

import io.github.restful_swagger.model.Usuario;

/**
 *
 * @author usuario
 */
@Component
public class UsuarioBuilder {

    private Long id;
    private LocalDate dataNascimento;
    private String nome;

    private UsuarioBuilder() {
    }

    public static UsuarioBuilder builder() {
        return new UsuarioBuilder();
    }

    public UsuarioBuilder id(Long id) {
        this.id = id;
        return this;
    }

    public UsuarioBuilder dataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
        return this;
    }

    public UsuarioBuilder nome(String nome) {
        this.nome = nome;
        return this;
    }

    public Usuario build() {
        Usuario usuario = new Usuario(this.id, this.dataNascimento, this.nome);
        return usuario;
    }
}
