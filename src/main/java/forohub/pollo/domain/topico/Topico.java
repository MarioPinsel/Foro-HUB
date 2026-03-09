package forohub.pollo.domain.topico;

import jakarta.persistence.*;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Topicos")
@Entity(name = "Topico")
public class Topico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String idUsuario;
    private String tituloTopico;
    private String mensaje;
    private LocalDateTime fechaRegistro;
    private String autor;
    private String descripcion;

    public Topico(DatosTopico datosTopico){
        this.idUsuario = datosTopico.idUsuario();
        this.tituloTopico = datosTopico.tituloTopico();
        this.mensaje = datosTopico.mensaje();
        this.fechaRegistro = LocalDateTime.now();
        this.autor = datosTopico.autor();
        this.descripcion = datosTopico.descripcion();
    }

    public void actualizar(@Valid DatosActualizarTopico datos){
        if(datos.descripcion() != null){
            this.descripcion = datos.descripcion();
            fechaRegistro = LocalDateTime.now();
        }
        if (datos.tituloTopico() != null){
            this.tituloTopico = datos.tituloTopico();
            fechaRegistro = LocalDateTime.now();
        }
        if (datos.mensaje() != null){
            this.mensaje = datos.mensaje();
            fechaRegistro = LocalDateTime.now();
        }
    }
}
