package com.ejercito.mesaAyuda.persistence.crud;

import com.ejercito.mesaAyuda.persistence.entity.Empleado;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface EmpleadoCrudRepository extends CrudRepository<Empleado,Integer> {
    List<Empleado> findByIdOrderByIdentificacionAsc(String identificacion);
    Optional<List<Empleado>> findByEstadoEmpleado(String activo);

    Optional<List<Empleado>> findByGradoFk(Integer idGrado);
}
