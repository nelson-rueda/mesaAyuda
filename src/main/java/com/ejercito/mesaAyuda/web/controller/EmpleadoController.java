package com.ejercito.mesaAyuda.web.controller;

import com.ejercito.mesaAyuda.domain.dto.EmpleadoDto;
import com.ejercito.mesaAyuda.domain.dto.RespuestaDto;
import com.ejercito.mesaAyuda.domain.service.EmpleadoServiceI;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*", methods = { RequestMethod.GET, RequestMethod.POST, RequestMethod.DELETE,
		RequestMethod.PUT })
@RequestMapping("/empleado")
public class EmpleadoController {
	@Autowired
	private EmpleadoServiceI empleadoServiceI;
	public EmpleadoController() {

	}	
	@GetMapping("/listEmpleados")
	public List<EmpleadoDto> buscarTodo(){
		return empleadoServiceI.buscarTodo();
	}

	@GetMapping("/empleadoPorIdendificacion/{identificacion}")
	public EmpleadoDto buscarEmpleadoIdentificacion(@PathVariable(name = "identificacion") String identificacion) {
		return empleadoServiceI.empleadoIdentificacion(identificacion);
	}
	
	@PostMapping("/crearEmpleado")
	public RespuestaDto crearEmpleado(@RequestBody EmpleadoDto empleadoDto) {
		return empleadoServiceI.crearEmpleado(empleadoDto);
	}

	@PutMapping("/editarEmpleado")
	public RespuestaDto actualizarEmpleado(@RequestBody EmpleadoDto empleadoDto){
		return empleadoServiceI.actualizarEmpleado(empleadoDto);
	}

}
