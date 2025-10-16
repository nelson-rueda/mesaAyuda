package com.ejercito.mesaAyuda.domain.service;

import com.ejercito.mesaAyuda.domain.dto.EmpleadoDto;
import com.ejercito.mesaAyuda.domain.dto.RespuestaDto;
import com.ejercito.mesaAyuda.domain.dto.UsuarioDto;

import java.util.List;

public interface UsuarioServiceI {

    public List<UsuarioDto> buscarTodo();
    public RespuestaDto crearUsuario(EmpleadoDto empleadoDto);
    public RespuestaDto actualizarUsuario(UsuarioDto usuarioDto);
    public UsuarioDto buscarUsuarioPorCedula(String cedula);
    public UsuarioDto buscarUsuarioPorCedulaAndPassword(String cedula, String pass);
    public RespuestaDto cambioContrasena(UsuarioDto usuarioDto);

}
