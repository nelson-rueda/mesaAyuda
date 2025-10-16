package com.ejercito.mesaAyuda.persistence.dao;

import com.ejercito.mesaAyuda.domain.dto.UsuarioXRolDto;
import com.ejercito.mesaAyuda.persistence.entity.UsuarioXRol;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
public class UsuarioXRolDao {

    @Autowired
    private UsuarioDao usuarioDao;

    public UsuarioXRol usuarioXRol(UsuarioXRolDto usuarioXRolDto) {
        UsuarioXRol usuarioXRoles = new UsuarioXRol();
        usuarioXRoles.setId(usuarioXRolDto.getId());
        usuarioXRoles.setUsuarioCrea(usuarioXRolDto.getUsuarioCrea());


        if (usuarioXRolDto.getUsuarioDto() != null) {
            usuarioXRoles.setUsuarioFk(usuarioDao.usuario(usuarioXRolDto.getUsuarioDto()));
        }

        return usuarioXRoles;
    }


}
