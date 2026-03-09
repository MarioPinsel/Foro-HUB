package forohub.pollo.controller;

import forohub.pollo.domain.topico.DatosActualizarTopico;

import forohub.pollo.domain.topico.TopicoRepository;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
@SecurityRequirement(name = "bearer-key")
public class ActualizarTopicoController {

    @Autowired
    private TopicoRepository repository;

    @Transactional
    @PutMapping("/topicos")
    public void actualizarTopico(@RequestBody @Valid DatosActualizarTopico datos){
        var topico = repository.getReferenceById(datos.id());
        if(topico != null){
            topico.actualizar(datos);
        }
    }
}
