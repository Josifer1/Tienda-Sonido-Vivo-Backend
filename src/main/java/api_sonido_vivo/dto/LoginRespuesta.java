package api_sonido_vivo.dto;

import api_sonido_vivo.entity.Rol;

public record LoginRespuesta(
        Long id,
        String nombre,
        String correo,
        Rol rol,
        String token
) {
}