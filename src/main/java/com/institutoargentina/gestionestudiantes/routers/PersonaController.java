
package com.institutoargentina.gestionestudiantes.routers;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.institutoargentina.gestionestudiantes.modelo.Persona;
import com.institutoargentina.gestionestudiantes.schemas.PersonaDTO;
import com.institutoargentina.gestionestudiantes.servicio.PersonaService;

@RestController
@RequestMapping("/api/personas")
public class PersonaController {

    private final PersonaService personaService;

    public PersonaController(PersonaService personaService) {
        this.personaService = personaService;
    }

    // Listar personas
    @GetMapping
    public ResponseEntity<List<PersonaDTO>> listar() {
        List<PersonaDTO> personas = personaService.listar()
                .stream()
                .map(PersonaDTO::fromEntity)
                .collect(Collectors.toList());

        return ResponseEntity.ok(personas);
    }

    // Buscar personas por DNI, nombre y apellido
    @GetMapping("/buscar")
    public ResponseEntity<List<PersonaDTO>> buscar(
            @RequestParam(required = false) String dni,
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) String apellido) {

        List<PersonaDTO> personas = personaService
                .buscarConFiltros(dni, nombre, apellido)
                .stream()
                .map(PersonaDTO::fromEntity)
                .collect(Collectors.toList());

        return ResponseEntity.ok(personas);
    }

    // Buscar persona por ID
    @GetMapping("/{id}")
    public ResponseEntity<PersonaDTO> obtenerPorId(
            @PathVariable Integer id) {
        return ResponseEntity.ok(
                PersonaDTO.fromEntity(personaService.obtenerPorId(id))
        );
    }

    // Registrar persona
    @PostMapping
    public ResponseEntity<PersonaDTO> crear(@RequestBody Persona persona) {
        Persona nueva = personaService.crear(persona);
        return ResponseEntity.ok(PersonaDTO.fromEntity(nueva));
    }

    // Actualizar persona
    @PutMapping("/{id}")
    public ResponseEntity<PersonaDTO> actualizar(
            @PathVariable Integer id,
            @RequestBody Persona persona) {
        Persona actualizada = personaService.actualizar(id, persona);
        return ResponseEntity.ok(PersonaDTO.fromEntity(actualizada));
    }

    // Eliminar persona
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        personaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
