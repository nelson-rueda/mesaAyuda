package com.ejercito.mesaAyuda.web.controller;

import com.ejercito.mesaAyuda.domain.dto.RespuestaDto;
import com.ejercito.mesaAyuda.domain.dto.UsuarioDto;
import com.ejercito.mesaAyuda.domain.service.UsuarioServiceI;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.DELETE,
		RequestMethod.PUT})
@RequestMapping("/usuario")
public class UsuarioController {

	@Autowired
	private UsuarioServiceI usuarioServiceI;

	public UsuarioController() {
	}

	@GetMapping("/usuarioList")
	public List<UsuarioDto> buscarTodo() {
		return usuarioServiceI.buscarTodo();
	}

	@PutMapping("/actualizarUsuario")
	public RespuestaDto actualizarUsuario(@RequestBody UsuarioDto usuarioDto) {
			return usuarioServiceI.actualizarUsuario(usuarioDto);
	}

	@GetMapping("/usuarioCedula/{cedula}")
	public ResponseEntity<UsuarioDto> buscarUsuarioCedula(@PathVariable(name = "cedula") String cedula) {
		UsuarioDto usuario = usuarioServiceI.buscarUsuarioPorCedula(cedula);
		if (usuario != null) {
			return new ResponseEntity<>(usuario, HttpStatus.OK);
		} else {
			return new ResponseEntity<>(null, HttpStatus.OK);
		}
	}
	
	@GetMapping("/usuarioCedulaPass/{cedula}/{pass}")
	public UsuarioDto buscarUsuarioCedulaPass(@PathVariable(name = "cedula") String cedula,
											  @PathVariable(name = "pass") String pass) {
		return usuarioServiceI.buscarUsuarioPorCedulaAndPassword(cedula, pass);
	}

	@PutMapping("/cambiarContrasena")
	public RespuestaDto cambioContrasena(@RequestBody UsuarioDto usuarioDto){
		return usuarioServiceI.cambioContrasena(usuarioDto);
	}

}
