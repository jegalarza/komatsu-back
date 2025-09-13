package com.komatsu.security;
import java.io.IOException;
import java.util.Collections;

import com.komatsu.model.Auth;
import com.komatsu.service.impl.UserDetailImplement;
import com.komatsu.token.Token;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class JWTAuthenticationFilter extends UsernamePasswordAuthenticationFilter{

    @Override
    public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response)
            throws AuthenticationException {

        Auth authCredenciales = new Auth();

        try {
            authCredenciales = new ObjectMapper().readValue(request.getReader(), Auth.class);
        } catch (Exception e) {
        }

        UsernamePasswordAuthenticationToken userPAT = new UsernamePasswordAuthenticationToken(
                authCredenciales.getEmail(),
                authCredenciales.getPassword(),
                Collections.emptyList()
        );

        return getAuthenticationManager().authenticate(userPAT);
    }

    @Override
    protected void successfulAuthentication(HttpServletRequest request, HttpServletResponse response, FilterChain chain,
                                            Authentication authResult) throws IOException, ServletException {

        UserDetailImplement userDetails = (UserDetailImplement) authResult.getPrincipal();

        // Asegúrate de que el rol esté siendo obtenido correctamente y añadido al token
        String token = Token.crearToken(
                userDetails.getUser(),
                userDetails.getNombre(),
                userDetails.getUsername(),
                userDetails.getRol(),  // Esto debe incluir el rol (admin, empleado, cliente)
                userDetails.getAuthorities().toString() // Esto puede incluir los roles adicionales o permisos
        );

        // Agregar el token al header Authorization
        response.addHeader("Authorization", "Bearer " + token);

        // Devolver el token JWT en el cuerpo de la respuesta
        response.setContentType("application/json");
        response.getWriter().write("{\"token\": \"Bearer " + token + "\"}");
        response.getWriter().flush();

        super.successfulAuthentication(request, response, chain, authResult);
    }








}
