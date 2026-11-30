package api_sonido_vivo.services;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import api_sonido_vivo.dto.LoginRespuesta;
import api_sonido_vivo.dto.LoginSolicitud;
import api_sonido_vivo.entity.Usuario;
import api_sonido_vivo.repository.UsuarioRepositorio;

@Service
public class AuthServicio {

    private final UsuarioRepositorio usuarioRepositorio;
    private final PasswordEncoder codificadorContrasena;
    private final JwtService jwtService;

    public AuthServicio(
        UsuarioRepositorio usuarioRepositorio,
        PasswordEncoder codificadorContrasena,
        JwtService jwtService) {

    this.usuarioRepositorio = usuarioRepositorio;
    this.codificadorContrasena = codificadorContrasena;
    this.jwtService = jwtService;
}

    public LoginRespuesta iniciarSesion(LoginSolicitud datos) {

        Usuario usuario = usuarioRepositorio
                .findByCorreo(datos.correo().trim().toLowerCase())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "Correo o contraseña incorrectos"));

        boolean coincide = codificadorContrasena.matches(
                datos.contrasena(),
                usuario.getContrasena());

        if (!coincide) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Correo o contraseña incorrectos");
        }

        String token = jwtService.generarToken(usuario);

        return new LoginRespuesta(
        usuario.getId(),
        usuario.getNombre(),
        usuario.getCorreo(),
        usuario.getRol(),
        token);
    }
}