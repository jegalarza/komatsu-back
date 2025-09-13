package com.komatsu.token;

import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import com.auth0.jwt.algorithms.Algorithm;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import com.auth0.jwt.JWT;

public class Token {

    private final static String TOKEN_SECRETO = "aLg3eqbV2S4pZd9AFiMh4mAcRAt1Y0Jb";
    private final static Long TOKEN_DURACION = 1000 * 60 * 60L;

    public static String crearToken(String user, String nombre, String correo, String rol, String roles) {
        // Verificar si el rol es nulo antes de agregarlo
        if (roles == null) {
            roles = "defaultRole";  // Asignar valor por defecto si no se proporcionan roles
        }

        // Crear el token JWT con los nuevos datos, incluyendo el rol del usuario
        return JWT.create()
                .withSubject(user) // Usar el nombre de usuario como sujeto
                .withClaim("nombre", nombre) // Incluir el nombre completo en el token
                .withClaim("correo", correo) // Incluir el correo del usuario en el token
                .withClaim("rol", rol) // Incluir el rol del usuario
                .withClaim("roles", roles) // Incluir los roles adicionales del usuario
                .withExpiresAt(new Date(System.currentTimeMillis() + TOKEN_DURACION)) // Expiración del token (1 hora)
                .sign(Algorithm.HMAC512(TOKEN_SECRETO.getBytes())); // Firmar el token
    }

    public static UsernamePasswordAuthenticationToken getAuth(String token) {
        try {
            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(TOKEN_SECRETO.getBytes())
                    .build()
                    .parseClaimsJws(token)
                    .getBody();

            String email = claims.getSubject();

            return new UsernamePasswordAuthenticationToken(email, null, Collections.emptyList());
        } catch (JwtException e) {
            return null;
        }
    }


}
