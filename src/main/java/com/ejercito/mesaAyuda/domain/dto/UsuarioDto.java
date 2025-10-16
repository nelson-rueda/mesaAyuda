package com.ejercito.mesaAyuda.domain.dto;

import lombok.Data;

import java.util.List;

@Data
public class UsuarioDto {

    private Long id;
    private String nombreUsuario;
    private String pass;
    private int intentosActivacion;
    private int intentosLogin;
    private String codigoActivacion;
    private boolean activo;

}
