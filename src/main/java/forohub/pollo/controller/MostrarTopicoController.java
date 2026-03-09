package forohub.pollo.controller;

import forohub.pollo.domain.topico.DatosListarTopico;
import forohub.pollo.domain.topico.TopicoRepository;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping
@SecurityRequirement(name = "bearer-key")
public class MostrarTopicoController {

    @Autowired
    private TopicoRepository repository;

    @GetMapping("/topicos")
    public List<DatosListarTopico> mostrarTopcios() {
        return repository.findAll()
                .stream()
                .map(DatosListarTopico::new)
                .toList();
    }

    @GetMapping("/topicos/{id}")
    public DatosListarTopico mostrarTopico(@PathVariable Long id) {

        var topico = repository.getReferenceById(id);

        return new DatosListarTopico(topico);
    }
}