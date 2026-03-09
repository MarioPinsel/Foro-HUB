package forohub.pollo.controller;

import forohub.pollo.domain.topico.TopicoRepository;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
@SecurityRequirement(name = "bearer-key")
public class BorrarTopicoController {
    @Autowired
    private TopicoRepository repository;

    @DeleteMapping("/topicos/{id}")
    public void borrar(@PathVariable Long id){
        if(repository.existsById(id)){
            repository.deleteById(id);
        }
    }
}
