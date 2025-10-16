package com.ejercito.mesaAyuda.domain.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JWTUtil {

    private final String SECRET_KEY = "secret";

    //la palabra builder() es como el new en programacion, este metodo crea el token, le da una fecha de cracion y cuanto tiempo va estar activo,
    // el ultimo numero de la operacion es el que ldice cuantas hora va estar activo en este caso el 10 equivale a 1 hora
    public String generationToken(UserDetails userDetails){

        return Jwts.builder().setSubject(userDetails.getUsername()).setIssuedAt(new Date())
                .claim("authorities", userDetails.getAuthorities()) //aqui se genera el rol dentro del token
                .setExpiration(new Date(new Date().getTime()+3600*1000))
                .signWith(SignatureAlgorithm.HS256,SECRET_KEY).compact();
    }

    //Metodo que valida el token
    public  boolean validateToken(String token, UserDetails userDetails){
        return userDetails.getUsername().equals(extractUSername(token))&& !isTokenExpired(token);
    }

    //Extrae el username del token
    public String extractUSername(String token){
        return  getClaims(token).getSubject();
    }
    //Valida si el token ya espiró
    public boolean isTokenExpired(String token){
        return getClaims(token).getExpiration().before(new Date());
    }

    //Claim es un tipo de dato propio de JWT
    private Claims getClaims(String token){
        return  Jwts.parser().setSigningKey(SECRET_KEY).parseClaimsJws(token).getBody();
    }
}
