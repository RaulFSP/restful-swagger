/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package io.github.restful_swagger.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import io.github.restful_swagger.model.Usuario;

/**
 *
 * @author usuario
 */
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

}
