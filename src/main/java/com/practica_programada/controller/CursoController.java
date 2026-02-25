package com.practica_programada.controller;

import com.practica_programada.domain.Curso;
import com.practica_programada.service.CursoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/curso")
public class CursoController {

    private final CursoService cursoService;

    public CursoController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @GetMapping("/listado")
    public String listado(Model model) {
        var cursos = cursoService.getCursos(false);

        model.addAttribute("cursos", cursos);
        model.addAttribute("totalCursos", cursos.size());
        model.addAttribute("curso", new Curso());

        return "/curso/listado";
    }

    @PostMapping("/guardar")
    public String guardar(Curso curso) {
        cursoService.save(curso);
        return "redirect:/curso/listado";
    }

    @GetMapping("/modificar/{idCurso}")
    public String modificar(@PathVariable("idCurso") Long idCurso, Model model) {
        Curso curso = cursoService.getCursoPorId(idCurso);
        model.addAttribute("curso", curso);
        return "/curso/modifica";
    }

    @PostMapping("/eliminar")
    public String eliminar(Curso curso) {
        cursoService.delete(curso);
        return "redirect:/curso/listado";
    }

    @GetMapping("/estudiantes/{idCurso}")
    public String estudiantesPorCurso(@PathVariable Long idCurso, Model model) {
        Curso curso = cursoService.getCursoPorId(idCurso);

        if (curso == null) {
            return "redirect:/curso/listado";
        }

        model.addAttribute("curso", curso);
        model.addAttribute("estudiantes", curso.getEstudiantes());
        model.addAttribute("totalEstudiantes", curso.getEstudiantes().size());

        return "/curso/estudiantes";
    }
}