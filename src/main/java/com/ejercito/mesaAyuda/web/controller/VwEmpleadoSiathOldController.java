package com.ejercito.mesaAyuda.web.controller;


import com.ejercito.mesaAyuda.domain.constantes.MensajeContantes;
import com.ejercito.mesaAyuda.domain.dto.EmpleadoDto;
import com.ejercito.mesaAyuda.domain.dto.RespuestaEmpleadoDto;
import com.ejercito.mesaAyuda.domain.service.EmpleadoServiceI;
import com.ejercito.mesaAyuda.domain.service.VwEmpleadosSiathOldServiceI;
import com.ejercito.mesaAyuda.persistence.entity.VwEmpleadosSiathOld;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@CrossOrigin(origins = "*", methods = { RequestMethod.GET, RequestMethod.POST, RequestMethod.DELETE,
		RequestMethod.PUT })
@RequestMapping("/empleadoSiath")
public class VwEmpleadoSiathOldController {

	@Autowired
	private VwEmpleadosSiathOldServiceI vwEmpleadosSiathServiceI;
	@Autowired
	private EmpleadoServiceI empleadoServiceI;

	public VwEmpleadoSiathOldController() {
	}
	
	@GetMapping("/empleadoSiathIdentificacion/{identifiacion}")
	public RespuestaEmpleadoDto buscarEmpleadoSiath(@PathVariable(name= "identifiacion") Long identifiacion){
		EmpleadoDto empleadoDto = empleadoServiceI.empleadoIdentificacion(identifiacion.toString());
		if (empleadoDto == null) {
			VwEmpleadosSiathOld empleadoSth = vwEmpleadosSiathServiceI.empleadoPorIdentificacion(identifiacion);
			if (empleadoSth != null) {
				return  new RespuestaEmpleadoDto(MensajeContantes.MSJ_CONSULTA_EXITOSA, empleadoSth.toDto(), true);
			} else {
				return new RespuestaEmpleadoDto("Usuario no existe en Siath", null, false);
			}
		}else {
			return new RespuestaEmpleadoDto("Usuario ya esta registrado en sistema", null, false);
		}
		
	}
	
}
