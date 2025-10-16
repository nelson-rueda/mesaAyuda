package com.ejercito.mesaAyuda.domain.repository;


import com.ejercito.mesaAyuda.persistence.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface UsuarioRepository extends JpaRepository<Usuario,Long> {

    Usuario findByNombreUsuario(String nombreUsuario);

    public Usuario findByNombreUsuarioAndPass(String usuario, String pass);

}
