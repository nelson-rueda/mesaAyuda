package com.ejercito.mesaAyuda.domain.service.impl;


import com.ejercito.mesaAyuda.domain.dto.UsuarioAutenticadoDto;
import com.ejercito.mesaAyuda.domain.dto.UsuarioDto;
import com.ejercito.mesaAyuda.domain.service.UsuarioServiceI;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailServiceImpl implements UserDetailsService {

    @Autowired
    private UsuarioServiceI usuarioServiceI;
    //Este metodo va y busca el usario y lo valida
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UsuarioDto usuarioDto = usuarioServiceI.buscarUsuarioPorCedula(username);
        UsuarioAutenticadoDto usuarioAutenticadoDto = new UsuarioAutenticadoDto(usuarioDto);
        if(usuarioDto != null){
          return new User(usuarioAutenticadoDto.getUsername(), "{noop}".concat(usuarioAutenticadoDto.getPassword()), usuarioAutenticadoDto.getAuthorities());
        }
        throw  new UsernameNotFoundException(username);
    }
}


