package com.ejercito.mesaAyuda.domain.repository;

import com.ejercito.mesaAyuda.persistence.entity.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmpleadoRepository extends JpaRepository<Empleado, Long>{

	public Empleado findByIdentificacion(String identificacion);
	
}
