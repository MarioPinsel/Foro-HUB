package forohub.pollo.domain.topico;

import jakarta.validation.constraints.NotNull;

public record DatosActualizarTopico(
        @NotNull Long id,
        String tituloTopico,
        String mensaje,
        String descripcion
)
{}
