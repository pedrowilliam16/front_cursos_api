package br.com.pw.front_cursos_api.modules.cursos.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import br.com.pw.front_cursos_api.modules.cursos.dto.CreateCursoDTO;
import br.com.pw.front_cursos_api.modules.cursos.dto.ListCursosDTO;
import br.com.pw.front_cursos_api.modules.cursos.services.CreateCursosService;
import br.com.pw.front_cursos_api.modules.cursos.services.DeleteCursosService;
import br.com.pw.front_cursos_api.modules.cursos.services.ListCursosService;
import br.com.pw.front_cursos_api.modules.cursos.services.UpdateCursosService;

@Controller
@RequestMapping("/cursos")
public class CursosController {

    @Autowired
    private CreateCursosService createCursosService;

    @Autowired
    private ListCursosService listCursosService;

    @Autowired
    private UpdateCursosService updateCursosService;

    @Autowired
    private DeleteCursosService deleteCursosService;

    @GetMapping("/home")
    public String home () {
        return "cursos/index";
    }

    @GetMapping("/cadastrar")
    public String cadastrar (Model model) {
        model.addAttribute("cursos", new CreateCursoDTO());
        return "cursos/cadastrar";
    }

    @PostMapping("/cadastrar")
    public String cadastrar (Model model,CreateCursoDTO cursos) {
        this.createCursosService.execute(cursos);
        System.out.println("Nome do curso "+ cursos.getNome());
        model.addAttribute("cursos", new CreateCursoDTO());
        return "redirect:/cursos/home";
    }


    @GetMapping("/listagem")
    public String listagem (Model model) {
        List<ListCursosDTO> cursos = listCursosService.execute();
        model.addAttribute("cursos", cursos);
        return "cursos/listagem";
    }

    @GetMapping("/atualizar")
    public String atualizar (Model model,@RequestParam String id) {
        CreateCursoDTO cursos = new CreateCursoDTO();
        model.addAttribute("cursos", cursos);
        model.addAttribute("id",id);
        return "cursos/atualizar";
    }

    @PostMapping("/atualizar")
    public String atualizarCurso(@RequestParam String id, @ModelAttribute CreateCursoDTO cursos) {
        updateCursosService.executeUpdate(id, cursos);
        return "redirect:/cursos/listagem";
    }

    @GetMapping("/deletar")
    public String delete (@RequestParam String id) {
        deleteCursosService.execute(id);
        return "redirect:/cursos/listagem";
    }
}
