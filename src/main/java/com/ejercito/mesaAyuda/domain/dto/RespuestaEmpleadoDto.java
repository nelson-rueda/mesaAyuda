package com.ejercito.mesaAyuda.domain.dto;

import lombok.Data;

@Data
public class RespuestaEmpleadoDto {

	private String mensaje;
	private VwEmpleadoSiathOldDto empleadoSth;
	private boolean estado;
	
	public RespuestaEmpleadoDto(String mensaje, VwEmpleadoSiathOldDto empleadoSth, boolean estado) {
		this.mensaje = mensaje;
		this.empleadoSth = empleadoSth;
		this.estado = estado;
	}

}
