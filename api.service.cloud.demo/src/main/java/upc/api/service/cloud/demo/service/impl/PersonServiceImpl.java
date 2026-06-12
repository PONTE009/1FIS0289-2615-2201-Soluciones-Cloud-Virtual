package upc.api.service.cloud.demo.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import upc.api.service.cloud.demo.entity.PersonaEntity;
import upc.api.service.cloud.demo.repository.PersonaRepository;
import upc.api.service.cloud.demo.service.PersonaService;

import java.util.List;

@Service
public class PersonServiceImpl implements PersonaService {

    @Autowired
    private PersonaRepository _personaRepository;

    @Override
    public List<PersonaEntity> listar() {
        List<PersonaEntity> lista = _personaRepository.findAll();
        return  lista;
    }

    @Override
    public PersonaEntity insertar(PersonaEntity personaEntity) {
        return _personaRepository.save(personaEntity);
    }
}
