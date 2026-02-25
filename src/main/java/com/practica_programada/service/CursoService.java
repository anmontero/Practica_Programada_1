package com.practica_programada.service;

import com.practica_programada.domain.Curso;
import com.practica_programada.repository.CursoRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CursoService {

    private final CursoRepository cursoRepository;

    public CursoService(CursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }

    @Transactional(readOnly = true)
    public List<Curso> getCursos(boolean activos) {
        List<Curso> lista = cursoRepository.findAll();

        if (activos) {
            lista.removeIf(c -> !c.isEstado());
        }

        return lista;
    }

    @Transactional(readOnly = true)
    public Curso getCursoPorId(Long idCurso) {
        return cursoRepository.findById(idCurso).orElse(null);
    }

    @Transactional
    public void save(Curso curso) {
        cursoRepository.save(curso);
    }

    @Transactional
    public void delete(Curso curso) {
        cursoRepository.delete(curso);
    }
}