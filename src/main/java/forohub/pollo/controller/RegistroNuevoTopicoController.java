package forohub.pollo.controller;


import forohub.pollo.domain.topico.DatosTopico;
import forohub.pollo.domain.topico.Topico;
import forohub.pollo.domain.topico.TopicoRepository;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
@SecurityRequirement(name = "bearer-key")
public class RegistroNuevoTopicoController {

    @Autowired
    private TopicoRepository repository;

    @Transactional
    @PostMapping("/topicos")
    public void registrarTopico(@RequestBody @Valid DatosTopico datosTopico){
        repository.save(new Topico(datosTopico));
    }
}
