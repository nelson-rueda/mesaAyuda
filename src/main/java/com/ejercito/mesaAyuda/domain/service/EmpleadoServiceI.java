package com.ejercito.mesaAyuda.domain.service;



import com.ejercito.mesaAyuda.domain.dto.EmpleadoDto;
import com.ejercito.mesaAyuda.domain.dto.RespuestaDto;

import java.util.List;

public interface EmpleadoServiceI {


	public List<EmpleadoDto> buscarTodo();
	public RespuestaDto crearEmpleado(EmpleadoDto empleadoDto);
	public RespuestaDto actualizarEmpleado(EmpleadoDto empleadoDto);
	public EmpleadoDto empleadoIdentificacion(String identificacion);

}
