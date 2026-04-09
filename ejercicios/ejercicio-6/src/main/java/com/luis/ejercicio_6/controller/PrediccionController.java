package com.luis.ejercicio_6.controller;

import org.springframework.ui.Model;
import com.luis.ejercicio_6.service.PrediccionService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PrediccionController {
    private final PrediccionService prediccionService;

    public PrediccionController(PrediccionService prediccionService) {
        this.prediccionService = prediccionService;
    }

    @GetMapping("/prediccion") // [cite: 77]
    public String verPrediccion(Model model) {
        model.addAttribute("semana", prediccionService.getPrevisionSemana());
        return "prediccion"; // [cite: 78]
    }
}
