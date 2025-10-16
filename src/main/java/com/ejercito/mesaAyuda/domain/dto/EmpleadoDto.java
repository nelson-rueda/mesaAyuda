package com.ejercito.mesaAyuda.domain.dto;

import lombok.Data;

@Data
public class EmpleadoDto {

    private Long id;
    private String nombres;
    private String apellidos;
    private String identificacion;
    private String idSiath;
    private String correoMesa;
    private String estadoEmpleado;
    private String activo;
    private String telefono;
    private String emailPersonal;
    private boolean notCorreoPer;
    private GradoDto gradoFk;
    private VmwUnidadesSthDto unidadLaborando;
    private VmwUnidadesSthDto unidadSoporte;
    private UsuarioDto usuarioDto;
    private String nombreCompleto;
}
