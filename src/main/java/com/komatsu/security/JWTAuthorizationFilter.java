package com.komatsu.security;

import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.Claim;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.komatsu.token.Token;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JWTAuthorizationFilter extends OncePerRequestFilter{

    private final static String TOKEN_SECRETO = "aLg3eqbV2S4pZd9AFiMh4mAcRAt1Y0Jb";

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        String header = request.getHeader("Authorization");

        if (header == null || !header.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        String token = header.substring(7);  // Obtener el token del encabezado
        try {
            // Validar y decodificar el token JWT
            DecodedJWT decodedJWT = JWT.require(Algorithm.HMAC512(TOKEN_SECRETO.getBytes()))
                    .build()
                    .verify(token);

            // Obtener el nombre de usuario desde los reclamos
            String username = decodedJWT.getClaim("username").asString();
            String rol = decodedJWT.getClaim("rol").asString(); // Obtener el rol directamente

            // Verificar que el rol no sea null y asignar un valor por defecto si es necesario
            if (rol == null) {
                rol = "default";  // Asignar un valor por defecto si el rol es nulo
            }

            // Obtener los roles desde el claim "roles"
            List<Claim> roles = decodedJWT.getClaims().get("roles") != null
                    ? decodedJWT.getClaims().get("roles").asList(Claim.class)
                    : Collections.emptyList();  // Si "roles" es nulo, asignar una lista vacía

            // Establecer la autenticación en el contexto de seguridad
            UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(username, null, getAuthorities(roles));
            SecurityContextHolder.getContext().setAuthentication(authentication);

        } catch (JWTVerificationException e) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        }

        filterChain.doFilter(request, response);
    }

    private Collection<? extends GrantedAuthority> getAuthorities(List<Claim> roles) {
        // Verificar que roles no esté vacío o nulo antes de aplicar stream()
        if (roles == null || roles.isEmpty()) {
            return Collections.emptyList();  // Devolver lista vacía si roles es null o vacío
        }

        // Convertir los roles del token en autoridades de Spring Security
        return roles.stream()
                .map(role -> new SimpleGrantedAuthority(role.asString())) // Asignar el valor del rol directamente
                .collect(Collectors.toList());
    }

}