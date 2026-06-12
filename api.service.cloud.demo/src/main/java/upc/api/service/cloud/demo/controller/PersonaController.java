package upc.api.service.cloud.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import upc.api.service.cloud.demo.entity.PersonaEntity;
import upc.api.service.cloud.demo.service.PersonaService;

import java.util.List;

@RestController
@RequestMapping("persona")
@CrossOrigin(origins = "*")
public class PersonaController {
    @Autowired
    private PersonaService _personaService;

    @GetMapping
    public List<PersonaEntity> listar(){
        return _personaService.listar();
    }

    @PostMapping
    public PersonaEntity insertar(PersonaEntity personaEntity){
        return _personaService.insertar(personaEntity);
    }
}
