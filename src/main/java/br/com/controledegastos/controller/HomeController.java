package br.com.controledegastos.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    // Quem abrir http://localhost:8080 é levado direto para a tela de gastos
    @GetMapping("/")
    public String inicio() {
        return "redirect:/gastos";
    }
}
