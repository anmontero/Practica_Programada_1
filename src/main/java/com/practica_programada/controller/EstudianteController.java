package com.practica_programada.controller;

import com.practica_programada.domain.Estudiante;
import com.practica_programada.service.CursoService;
import com.practica_programada.service.EstudianteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/estudiante")
public class EstudianteController {

    private final EstudianteService estudianteService;
    private final CursoService cursoService;

    public EstudianteController(EstudianteService estudianteService, CursoService cursoService) {
        this.estudianteService = estudianteService;
        this.cursoService = cursoService;
    }

    @GetMapping("/listado")
    public String listado(Model model) {
        var estudiantes = estudianteService.getEstudiantes(false);
        var cursos = cursoService.getCursos(false);

        model.addAttribute("estudiantes", estudiantes);
        model.addAttribute("totalEstudiantes", estudiantes.size());
        model.addAttribute("estudiante", new Estudiante());
        model.addAttribute("cursos", cursos);

        return "/estudiante/listado";
    }

    @PostMapping("/guardar")
    public String guardar(Estudiante estudiante) {

        // ✅ Si viene "curso.idCurso" vacío, lo convertimos a null para permitir estudiante sin curso
        if (estudiante.getCurso() != null && estudiante.getCurso().getIdCurso() == null) {
            estudiante.setCurso(null);
        }

        estudianteService.save(estudiante);
        return "redirect:/estudiante/listado";
    }

    @GetMapping("/modificar/{idEstudiante}")
    public String modificar(@PathVariable("idEstudiante") Long idEstudiante, Model model) {
        Estudiante estudiante = new Estudiante();
        estudiante.setIdEstudiante(idEstudiante);

        estudiante = estudianteService.getEstudiante(estudiante);

        var cursos = cursoService.getCursos(false);
        model.addAttribute("estudiante", estudiante);
        model.addAttribute("cursos", cursos);

        return "/estudiante/modifica";
    }

    @PostMapping("/eliminar")
    public String eliminar(Estudiante estudiante) {
        estudianteService.delete(estudiante);
        return "redirect:/estudiante/listado";
    }
}