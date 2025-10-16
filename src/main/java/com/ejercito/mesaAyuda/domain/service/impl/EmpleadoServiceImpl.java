package com.ejercito.mesaAyuda.domain.service.impl;


import com.ejercito.mesaAyuda.domain.constantes.MensajeContantes;
import com.ejercito.mesaAyuda.domain.dto.EmpleadoDto;
import com.ejercito.mesaAyuda.domain.dto.RespuestaDto;
import com.ejercito.mesaAyuda.domain.repository.EmpleadoRepository;
import com.ejercito.mesaAyuda.domain.service.EmpleadoServiceI;
import com.ejercito.mesaAyuda.domain.service.UsuarioServiceI;
import com.ejercito.mesaAyuda.persistence.dao.EmpleadoDao;
import com.ejercito.mesaAyuda.persistence.entity.Empleado;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmpleadoServiceImpl implements EmpleadoServiceI {
	@Autowired
	private EmpleadoRepository empleadoRepository;
	@Autowired
	private UsuarioServiceI usuarioServiceI;

	@Autowired
	private EmpleadoDao empleadoDao;


	public EmpleadoServiceImpl() {

	}

	@Override
	public List<EmpleadoDto> buscarTodo() {
		List<Empleado> empleados = empleadoRepository.findAll();
		if (empleados != null) {
			List<EmpleadoDto> empleadoDtos = new ArrayList<>();
			empleados.forEach(empleado -> {
				empleadoDtos.add(empleadoDao.empleadoDtoAll(empleado));
			});
			return empleadoDtos;
		}
		return null;
	}

	@Override
	public RespuestaDto crearEmpleado(EmpleadoDto empleadoDto) {
		try {
			Empleado empleado = empleadoRepository.save(empleadoDao.empleado(empleadoDto));
			if(empleado != null){
				usuarioServiceI.crearUsuario(empleadoDao.empleadoDto(empleado));
				return new RespuestaDto(MensajeContantes.MSJ_CREACION_EXITOSA, true, 1);
			}else {
				return new RespuestaDto(MensajeContantes.MSJ_WARN_OPERACION_INCORRECTA, true, 2);
			}
		} catch (Exception e) {
			return new RespuestaDto(MensajeContantes.MSJ_ERROR_CONTACTE_ADMIN, false, 3);
		}
	}

	@Override
	public RespuestaDto actualizarEmpleado(EmpleadoDto empleadoDto){
		if (empleadoDto.getId() != null) {
			if (empleadoRepository.findById(empleadoDto.getId()).isPresent()) {
				Empleado empleado = empleadoDao.empleado(empleadoDto);
				empleadoRepository.save(empleado);
				return new RespuestaDto(MensajeContantes.MSJ_ACTUALIZACION_EXITOSA, true, 1) ;
			} else {
				return new RespuestaDto(MensajeContantes.MSJ_WARN_OPERACION_INCORRECTA, true, 2) ;
			}
		} else {
			return new RespuestaDto(MensajeContantes.MSJ_ERROR_CONTACTE_ADMIN, false, 3) ;
		}
	}
	
	
	@Override
	public EmpleadoDto empleadoIdentificacion(String identificacion) {
		Empleado empleado = empleadoRepository.findByIdentificacion(identificacion);
		if (empleado != null){
			return empleadoDao.empleadoDto(empleado);
		}
		return null;
	}

}
