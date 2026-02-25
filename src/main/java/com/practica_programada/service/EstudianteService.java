package com.practica_programada.service;

import com.practica_programada.domain.Estudiante;
import com.practica_programada.repository.EstudianteRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EstudianteService {

    private final EstudianteRepository estudianteRepository;

    public EstudianteService(EstudianteRepository estudianteRepository) {
        this.estudianteRepository = estudianteRepository;
    }

    @Transactional(readOnly = true)
    public List<Estudiante> getEstudiantes(boolean activos) {
        List<Estudiante> lista = estudianteRepository.findAll();

        if (activos) {
            lista.removeIf(e -> !e.isEstado());
        }

        return lista;
    }

    @Transactional(readOnly = true)
    public Estudiante getEstudiante(Estudiante estudiante) {
        return estudianteRepository.findById(estudiante.getIdEstudiante()).orElse(null);
    }

    @Transactional
    public void save(Estudiante estudiante) {
        // No hace falta validar null porque estado es boolean primitivo
        estudianteRepository.save(estudiante);
    }

    @Transactional
    public void delete(Estudiante estudiante) {
        estudianteRepository.delete(estudiante);
    }
}