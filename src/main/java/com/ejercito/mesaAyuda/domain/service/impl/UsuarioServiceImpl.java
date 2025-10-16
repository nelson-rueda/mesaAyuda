package com.ejercito.mesaAyuda.domain.service.impl;

import com.ejercito.mesaAyuda.domain.constantes.MensajeContantes;
import com.ejercito.mesaAyuda.domain.dto.EmpleadoDto;
import com.ejercito.mesaAyuda.domain.dto.RespuestaDto;
import com.ejercito.mesaAyuda.domain.dto.UsuarioDto;
import com.ejercito.mesaAyuda.domain.repository.UsuarioRepository;
import com.ejercito.mesaAyuda.domain.repository.UsuarioXRolRepository;
import com.ejercito.mesaAyuda.domain.service.UsuarioServiceI;
import com.ejercito.mesaAyuda.persistence.dao.EmpleadoDao;
import com.ejercito.mesaAyuda.persistence.dao.UsuarioDao;
import com.ejercito.mesaAyuda.persistence.entity.Rol;
import com.ejercito.mesaAyuda.persistence.entity.Usuario;
import com.ejercito.mesaAyuda.persistence.entity.UsuarioXRol;
import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioServiceImpl implements UsuarioServiceI {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private UsuarioDao usuarioDao;

    @Autowired
    private EmpleadoDao empleadoDao;

    @Autowired
    private UsuarioXRolRepository usuarioXRolRepository;



    @Override
    public List<UsuarioDto> buscarTodo() {
        List<Usuario> usuarios = usuarioRepository.findAll();
        if (usuarios != null){
            List<UsuarioDto> usuarioDtos = new ArrayList<>();
            usuarios.forEach(usuario -> {
                usuarioDtos.add(usuarioDao.usuarioDto(usuario));
            });
            return usuarioDtos;
        }
        return null;
    }

    @Override
    public RespuestaDto crearUsuario(EmpleadoDto empleadoDto) {
        try {
            Usuario usuario = new Usuario();
            usuario.setEmpleadoFk(empleadoDao.empleado(empleadoDto));
            usuario.setNombreUsuario(empleadoDto.getIdentificacion());
            usuario.setPass(DigestUtils.md5Hex("Colombia01*"));
            usuario.setIntentosActivacion(0);
            usuario.setIntentosLogin(0);
            usuario.setCodigoActivacion("2255");
            usuario.setActivo(true);
            usuarioRepository.save(usuario);
            UsuarioXRol usuarioXRol = new UsuarioXRol();
            usuarioXRol.setUsuarioFk(usuario);
            Rol roles = new Rol();
            roles.setCodigo("USER");
            usuarioXRol.setRolFk(roles);
            usuarioXRolRepository.save(usuarioXRol);
            return new RespuestaDto(MensajeContantes.MSJ_CREACION_EXITOSA, true, 1);
        }catch (Exception e){
            return new RespuestaDto(MensajeContantes.MSJ_ERROR_CONTACTE_ADMIN, false, 3);
        }

    }

    @Override
    public RespuestaDto actualizarUsuario(UsuarioDto usuarioDto){
        try {
            if (usuarioDto.getId() != null) {
                if (usuarioRepository.findById(usuarioDto.getId()).isPresent()) {
                    Usuario usuario = usuarioDao.usuario(usuarioDto);
                    usuarioRepository.save(usuario);
                    return new RespuestaDto(MensajeContantes.MSJ_ACTUALIZACION_EXITOSA, true, 1) ;
                } else {
                    return new RespuestaDto(MensajeContantes.MSJ_ERROR_CONTACTE_ADMIN, true, 2) ;
                }
            } else {
                return new RespuestaDto(MensajeContantes.MSJ_ERROR_CONTACTE_ADMIN, true, 2) ;
            }
        }catch (Exception e){
            return new RespuestaDto(MensajeContantes.MSJ_ERROR_CONTACTE_ADMIN, false, 3) ;
        }
    }

    @Override
    public UsuarioDto buscarUsuarioPorCedula(String cedula) {
        Usuario usuario = usuarioRepository.findByNombreUsuario(cedula);
        if (usuario != null){
            return usuarioDao.usuarioDto(usuario);
        }
        return null;
    }

    @Override
    public UsuarioDto buscarUsuarioPorCedulaAndPassword(String cedula, String pass) {
        Usuario usuario = usuarioRepository.findByNombreUsuarioAndPass(cedula, DigestUtils.md5Hex(pass));
        if (usuario != null){
            return usuarioDao.usuarioDto(usuario);
        }
        return null;
    }

    @Override
    public RespuestaDto cambioContrasena(UsuarioDto usuarioDto) {
        try {
            if (usuarioDto.getId() != null) {
                Optional<Usuario> usuario = usuarioRepository.findById(usuarioDto.getId());
                if (usuario.isPresent()) {
                    usuario.get().setPass(DigestUtils.md5Hex(usuarioDto.getPass()));
                    usuarioRepository.save(usuario.get());
                    return new RespuestaDto(MensajeContantes.MSJ_ACTUALIZACION_EXITOSA, true, 1) ;
                } else {
                    return new RespuestaDto(MensajeContantes.MSJ_ERROR_CONTACTE_ADMIN, true, 2) ;
                }
            } else {
                return new RespuestaDto(MensajeContantes.MSJ_ERROR_CONTACTE_ADMIN, true, 2) ;
            }
        }catch (Exception e){
            return new RespuestaDto(MensajeContantes.MSJ_ERROR_CONTACTE_ADMIN, false, 3) ;
        }
    }

}
