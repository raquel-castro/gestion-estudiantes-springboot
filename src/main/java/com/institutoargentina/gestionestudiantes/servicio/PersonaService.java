
package com.institutoargentina.gestionestudiantes.servicio;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.institutoargentina.gestionestudiantes.dao.PersonaRepository;
import com.institutoargentina.gestionestudiantes.modelo.Persona;

@Service
public class PersonaService {

    private final PersonaRepository personaRepository;

    public PersonaService(PersonaRepository personaRepository) {
        this.personaRepository = personaRepository;
    }

    // Listar todas las personas
    public List<Persona> listar() {
        return personaRepository.findAll();
    }

    // Buscar personas por DNI, nombres y apellidos
    public List<Persona> buscarConFiltros(
            String dni, String nombre, String apellido) {

        dni = (dni == null || dni.isBlank()) ? null : dni.trim();
        nombre = (nombre == null || nombre.isBlank()) ? null : nombre.trim();
        apellido = (apellido == null || apellido.isBlank()) ? null : apellido.trim();

        return personaRepository.buscarConFiltros(dni, nombre, apellido);
    }

    // Buscar persona por ID
    public Persona obtenerPorId(Integer id) {
        return personaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Persona no encontrada con id " + id));
    }

    // Registrar persona
    @Transactional
    public Persona crear(Persona persona) {
        return personaRepository.save(persona);
    }

    // Actualizar persona
    @Transactional
    public Persona actualizar(Integer id, Persona datos) {
        Persona existente = obtenerPorId(id);

        existente.setDni(datos.getDni());
        existente.setNombres(datos.getNombres());
        existente.setApellidos(datos.getApellidos());
        existente.setTelefono(datos.getTelefono());
        existente.setCorreo(datos.getCorreo());
        existente.setDireccion(datos.getDireccion());
        existente.setFechaNacimiento(datos.getFechaNacimiento());
        existente.setIdDistrito(datos.getIdDistrito());

        return personaRepository.save(existente);
    }

    // Eliminar persona
    @Transactional
    public void eliminar(Integer id) {
        Persona existente = obtenerPorId(id);
        personaRepository.delete(existente);
    }
}
