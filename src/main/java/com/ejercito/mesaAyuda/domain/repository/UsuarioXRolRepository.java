package com.ejercito.mesaAyuda.domain.repository;

import com.ejercito.mesaAyuda.persistence.entity.UsuarioXRol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface UsuarioXRolRepository extends JpaRepository<UsuarioXRol, Long> {

    @Query(value = "SELECT R.CODIGO, U.NOMBRE_USUARIO " +
            "FROM USUARIO_X_ROL UXR " +
            "INNER JOIN ROL R ON UXR.ROL_FK = R.CODIGO " +
            "INNER JOIN USUARIO U ON UXR.USUARIO_FK = U.ID " +
            "INNER JOIN EMPLEADO EMP ON U.ID = EMP.ID " +
            "WHERE U.NOMBRE_USUARIO = ?1 ", nativeQuery = true)
    List<UsuarioXRol> rolesXUsuario (String identificacion);

}
