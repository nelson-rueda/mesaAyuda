package com.ejercito.mesaAyuda.domain.service.impl;

import com.ejercito.mesaAyuda.domain.repository.VwEmpleadosSiathOldRepository;
import com.ejercito.mesaAyuda.domain.service.VwEmpleadosSiathOldServiceI;
import com.ejercito.mesaAyuda.persistence.entity.VwEmpleadosSiathOld;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

@Service
public class VwEmpleadoSiathOldServiceImpl implements VwEmpleadosSiathOldServiceI {

	private VwEmpleadosSiathOldRepository vwEmpleadosSiathOldRepository;

	@Autowired
	public VwEmpleadoSiathOldServiceImpl(VwEmpleadosSiathOldRepository vwEmpleadosSiathOldRepository){
		this.vwEmpleadosSiathOldRepository = vwEmpleadosSiathOldRepository;
	}
	
	@Override
	public VwEmpleadosSiathOld empleadoPorIdentificacion(Long identifiacion) {
		VwEmpleadosSiathOld empleado = vwEmpleadosSiathOldRepository.findByIdentificacion(identifiacion);
		if (empleado!=null) {
			return empleado;
		}
		return null;
	}

}
