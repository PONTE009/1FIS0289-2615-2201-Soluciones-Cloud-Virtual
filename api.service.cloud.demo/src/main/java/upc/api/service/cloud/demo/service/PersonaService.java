package upc.api.service.cloud.demo.service;

import upc.api.service.cloud.demo.entity.PersonaEntity;

import java.util.List;

public interface PersonaService {
    List<PersonaEntity> listar();
    PersonaEntity insertar (PersonaEntity personaEntity);
}
