package com.example.AbeniProject.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    // Página inicial
    @GetMapping("/")
    public String home() {
        return "redirect:/login.html"; // redireciona para login
    }

    // Login (caso queira acesso direto)
    @GetMapping("/login")
    public String login() {
        return "redirect:/login.html";
    }

    // Registro (caso queira acesso direto)
    @GetMapping("/registro")
    public String registro() {
        return "redirect:/registro.html";
    }
}
