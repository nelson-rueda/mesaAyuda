package com.ejercito.mesaAyuda.domain.repository;

import com.ejercito.mesaAyuda.persistence.entity.VwEmpleadosSiathOld;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;

@Repository
public interface VwEmpleadosSiathOldRepository extends JpaRepository<VwEmpleadosSiathOld, BigDecimal>{

    VwEmpleadosSiathOld findByIdentificacion(Long ccEmpleadoSiath);

}
