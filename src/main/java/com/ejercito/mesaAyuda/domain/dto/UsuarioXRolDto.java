package com.ejercito.mesaAyuda.domain.dto;


import lombok.Data;

@Data
public class UsuarioXRolDto {

        private Long id;
        private String ipEquipo;
        private RolDto rolDto;
        private UsuarioDto usuarioDto;
        private String usuarioCrea;



}
