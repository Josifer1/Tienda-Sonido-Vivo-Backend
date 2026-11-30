package api_sonido_vivo.services;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Service;

import api_sonido_vivo.entity.Usuario;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

    // mínimo 32 caracteres para HS256
    private static final String CLAVE_SECRETA =
            "sonidovivo2026jwtclavesecretasegura123";

    private final Key llave = Keys.hmacShaKeyFor(
            CLAVE_SECRETA.getBytes(StandardCharsets.UTF_8));

    public String generarToken(Usuario usuario) {

        return Jwts.builder()
                .subject(usuario.getCorreo())
                .claim("rol", usuario.getRol().name())
                .claim("nombre", usuario.getNombre())
                .issuedAt(new Date())
                .expiration(
                        new Date(System.currentTimeMillis()
                                + 1000L * 60 * 60 * 24))
                .signWith(llave)
                .compact();
    }

}