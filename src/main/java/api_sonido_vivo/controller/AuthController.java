package api_sonido_vivo.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import api_sonido_vivo.dto.LoginRespuesta;
import api_sonido_vivo.dto.LoginSolicitud;
import api_sonido_vivo.services.AuthServicio;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Autenticación", description = "Login de usuarios")
public class AuthController {

    private final AuthServicio authServicio;

    public AuthController(AuthServicio authServicio) {
        this.authServicio = authServicio;
    }

    @PostMapping("/login")
    @Operation(summary = "Iniciar sesión")
    public LoginRespuesta login(
            @Valid @RequestBody LoginSolicitud datos) {

        return authServicio.iniciarSesion(datos);
    }
}