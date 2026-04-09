package com.luis.ejercicio_5.controller;

import com.luis.ejercicio_5.service.PersonaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PersonaController {

    private final PersonaService personaService;

    public PersonaController(PersonaService personaService) {
        this.personaService = personaService;
    }

    @GetMapping("/personas")
    public String listado(Model model) {
        model.addAttribute("lista", personaService.find(10));
        return "personas";
    }

    @GetMapping("/personas/una")
    public String unaPersona(Model model) {
        model.addAttribute("persona", personaService.findOne());
        return "persona-unica";
    }
}
