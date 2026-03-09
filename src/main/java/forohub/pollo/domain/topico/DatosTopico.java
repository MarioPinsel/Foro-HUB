package forohub.pollo.domain.topico;

import jakarta.validation.constraints.NotBlank;

public record DatosTopico(
        @NotBlank String idUsuario,
        @NotBlank String tituloTopico,
        @NotBlank String mensaje,
        @NotBlank String autor,
        @NotBlank String descripcion

) {
}
