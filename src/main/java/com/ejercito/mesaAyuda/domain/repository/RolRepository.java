package com.ejercito.mesaAyuda.domain.repository;


import com.ejercito.mesaAyuda.persistence.entity.Rol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface RolRepository extends JpaRepository<Rol, String> {
    @Query(value = "SELECT r FROM Rol r WHERE r.nombre = :nombre")
    Rol findByNombre(@Param("nombre") String nombre);
}
