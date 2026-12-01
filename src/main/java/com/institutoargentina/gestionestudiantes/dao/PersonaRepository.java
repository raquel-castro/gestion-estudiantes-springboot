
package com.institutoargentina.gestionestudiantes.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.institutoargentina.gestionestudiantes.modelo.Persona;

public interface PersonaRepository extends JpaRepository<Persona, Integer> {

    @Query(value = """
        SELECT *
        FROM persona
        WHERE (CAST(:dni AS TEXT) IS NULL OR dni = CAST(:dni AS TEXT))
        AND (CAST(:nombre AS TEXT) IS NULL OR nombres ILIKE
             '%' || CAST(:nombre AS TEXT) || '%')
        AND (CAST(:apellido AS TEXT) IS NULL OR apellidos ILIKE
             '%' || CAST(:apellido AS TEXT) || '%')
        """, nativeQuery = true)
    List<Persona> buscarConFiltros(
            @Param("dni") String dni,
            @Param("nombre") String nombre,
            @Param("apellido") String apellido
    );
}
