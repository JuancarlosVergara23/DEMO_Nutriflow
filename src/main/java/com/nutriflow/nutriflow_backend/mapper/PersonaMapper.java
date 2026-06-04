package com.nutriflow.nutriflow_backend.mapper;

import org.springframework.stereotype.Component;

import com.nutriflow.nutriflow_backend.dto.PersonaDTO;
import com.nutriflow.nutriflow_backend.model.Persona;
import com.nutriflow.nutriflow_backend.model.Tipo;

@Component
public class PersonaMapper {

    // Entity -> DTO
    public PersonaDTO toDTO(Persona persona) {

        if (persona == null) {
            return null;
        }

        PersonaDTO dto = new PersonaDTO();

        dto.setIdPersona(persona.getIdPersona());
        dto.setNombre(persona.getNombre());
        dto.setCorreo(persona.getCorreo());

        // Puedes quitar esto si no quieres devolver passwords
//        dto.setPassword(persona.getPassword());

        dto.setTelefono(persona.getTelefono());

        if (persona.getTipo() != null) {

            dto.setIdTipo(persona.getTipo().getIdTipo());
            dto.setNombreTipo(persona.getTipo().getNombre());
        }

        return dto;
    }

    // DTO -> Entity
    public Persona toEntity(PersonaDTO dto) {

        if (dto == null) {
            return null;
        }

        Persona persona = new Persona();

        persona.setIdPersona(dto.getIdPersona());
        persona.setNombre(dto.getNombre());
        persona.setCorreo(dto.getCorreo());
        persona.setPassword(dto.getPassword());
        persona.setTelefono(dto.getTelefono());

        if (dto.getIdTipo() != null) {

            Tipo tipo = new Tipo();
            tipo.setIdTipo(dto.getIdTipo());

            persona.setTipo(tipo);
        }

        return persona;
    }
}