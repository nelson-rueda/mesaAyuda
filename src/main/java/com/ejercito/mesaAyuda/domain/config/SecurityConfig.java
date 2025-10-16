package com.ejercito.mesaAyuda.domain.config;


import com.ejercito.mesaAyuda.domain.config.filter.JwtFilterRequest;
import com.ejercito.mesaAyuda.domain.service.impl.UserDetailServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@EnableWebSecurity
@Configuration
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class SecurityConfig extends WebSecurityConfigurerAdapter {

    @Autowired
    private UserDetailServiceImpl userDetailServiceImpl;

    @Autowired
    private JwtFilterRequest jwtFilterRequest;

    //configuracion de Spring security
    //Este metodo cambia la configuracion de usuario y contraseña por defecto que trae spring
    //Se debe borrar el super que viene dentro del metodo por defecto
    @Override
    protected void configure(AuthenticationManagerBuilder auth) throws Exception {
        auth.userDetailsService(userDetailServiceImpl);
    }

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        try {
            http.csrf().disable()
                    .authorizeRequests()
//                    .antMatchers("/**/autenticacion").permitAll()//En esta linea le decimos que todo lo que llegue por authenticate name endpoint del controller lo permita
//                    .antMatchers("/**/validarToken").permitAll()
//                    .antMatchers("/**/usuarioCedulaPass/{cedula}/*").permitAll()
//                    .antMatchers("/**/usuarioCedula/{cedula}").permitAll()
//                    .antMatchers("/**/version").permitAll()
                    .antMatchers("/**/").permitAll()
                    .anyRequest().authenticated()
                    .and()
                    .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS);
            http.addFilterBefore(jwtFilterRequest, UsernamePasswordAuthenticationFilter.class);
        }catch (Exception e) {
            System.out.println("error login " + e);
        }
    }

    //configuracion para JWT
    //La anotacion bean se carga al iniciar el programa  me permite mostrar de manera global el metodo que esta adornado con ella
    @Override
    @Bean
    public AuthenticationManager authenticationManagerBean() throws Exception {
        return super.authenticationManagerBean();
    }
}


