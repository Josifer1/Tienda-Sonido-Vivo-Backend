package api_sonido_vivo.dto;

import jakarta.validation.constraints.NotBlank;

public record LoginSolicitud(

        @NotBlank(message = "El correo es obligatorio")
        String correo,

        @NotBlank(message = "La contraseña es obligatoria")
        String contrasena

) {
}