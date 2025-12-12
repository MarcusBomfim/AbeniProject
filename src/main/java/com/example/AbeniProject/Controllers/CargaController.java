package com.example.AbeniProject.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.AbeniProject.Models.Carga;
import com.example.AbeniProject.Service.CargaService;

@RestController
@RequestMapping("/api/cargas")
@CrossOrigin("*")
public class CargaController {

    @Autowired
    private CargaService service;

    @PostMapping
    public Carga criar(@RequestBody Carga c) {
        return service.salvar(c);
    }

    @GetMapping
    public List<Carga> listar() {
        return service.listar();
    }
}
