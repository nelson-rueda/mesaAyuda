package com.ejercito.mesaAyuda.domain.dto;

import lombok.Data;

@Data
public class RespuestaDto {
	
	private String msj;

	/**
	 * 1 exito
	 * 2 advertencia
	 * 3 error
	 */
	private int codigo;
	private boolean estado;
	
	public RespuestaDto(String msj, boolean estado, int codigo) {
		this.msj = msj;
		this.estado = estado;
		this.codigo = codigo;
	}
	
	
}
