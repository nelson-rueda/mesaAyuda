package com.ejercito.mesaAyuda.domain.config.filter;


import com.ejercito.mesaAyuda.domain.config.JWTUtil;
import com.ejercito.mesaAyuda.domain.service.impl.UserDetailServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

//Esta clase pertenece a la configuracion de JWT y se debe extender de  OncePerRequestFilter, se debe sobreescribir el metodo ya que la clase es abstrata
@Component
public class JwtFilterRequest extends OncePerRequestFilter {

    //Se inyecta JWTUtil
    @Autowired
    private JWTUtil jwtUtil;

    @Autowired
    private UserDetailServiceImpl userDetailServiceImpl;

    //Este metodo filtra todo lo que llegue por http y lo valida
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        //La palabra autorization es un parametro que viene por el header desde la peticion HTTP
        String authorizationHeader = request.getHeader("Authorization");
        //La palabra bearer es una parametro que viene por el header desde la peticion http
        if (authorizationHeader != null && authorizationHeader.startsWith("Bearer")) {
            //Esta linea nos permite quitar el bearer que trae el token
            String jwt = authorizationHeader.substring(7);
            String username = jwtUtil.extractUSername(jwt);
            //El SecurityContextHolder es donde se creea toda la seguridad, y de este traemos el getContext() y el getAuthentication()
            if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                UserDetails userDetails = userDetailServiceImpl.loadUserByUsername(username);
                if (jwtUtil.validateToken(jwt, userDetails)) {
                    UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                    authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(authToken);
                }
            }
        }
        filterChain.doFilter(request, response);
    }
}
