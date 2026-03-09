package forohub.pollo.domain.topico;

import java.time.LocalDateTime;

public record DatosListarTopico(
        Long id,
        String idUsuario,
        String tituloTopico,
        String mensaje,
        LocalDateTime fechaRegistro,
        String autor,
        String descripcion

) {
    public DatosListarTopico(Topico topico){
        this(
                topico.getId(),
                topico.getIdUsuario(),
                topico.getTituloTopico(),
                topico.getMensaje(),
                topico.getFechaRegistro(),
                topico.getAutor(),
                topico.getDescripcion()
        );
    }


}