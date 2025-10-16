package com.ejercito.mesaAyuda.persistence.dao;

import com.ejercito.mesaAyuda.domain.dto.UsuarioDto;
import com.ejercito.mesaAyuda.domain.repository.UsuarioRepository;
import com.ejercito.mesaAyuda.persistence.entity.Usuario;
import com.ejercito.mesaAyuda.web.util.UtilPassword;
import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
public class UsuarioDao {

    public Usuario usuario(UsuarioDto usuarioDto) {
        Usuario usuario = new Usuario();
        usuario.setId(usuarioDto.getId());
        usuario.setNombreUsuario(usuarioDto.getNombreUsuario());
        usuario.setPass(usuarioDto.getPass());
        usuario.setIntentosActivacion(usuarioDto.getIntentosActivacion());
        usuario.setCodigoActivacion(usuarioDto.getCodigoActivacion());
        return usuario;
    }

    public UsuarioDto usuarioDto(Usuario usuario) {
        UsuarioDto usuarioDto = new UsuarioDto();
        usuarioDto.setId(usuario.getId());
        usuarioDto.setNombreUsuario(usuario.getNombreUsuario());
        usuarioDto.setPass(usuario.getPass());
        usuarioDto.setIntentosActivacion(usuario.getIntentosActivacion());
        usuarioDto.setIntentosLogin(usuario.getIntentosLogin());
        usuarioDto.setCodigoActivacion(usuario.getCodigoActivacion());
        return usuarioDto;
    }

    public UsuarioDto usuarioDtoSimple(Usuario usuario) {
        UsuarioDto usuarioDto = new UsuarioDto();
        usuarioDto.setId(usuario.getId());
        usuarioDto.setNombreUsuario(usuario.getNombreUsuario());
        return usuarioDto;
    }


}