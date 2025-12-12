package com.example.AbeniProject.Controllers;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.AbeniProject.Models.Veiculo;
import com.example.AbeniProject.Service.VeiculoService;



@RestController
@RequestMapping("/api/veiculos")
@CrossOrigin("*")
public class VeiculoController {

    @Autowired
    private VeiculoService service;

    @PostMapping
    public Veiculo criar(@RequestBody Veiculo v) {
        return service.salvar(v);
    }

    @GetMapping
    public List<Veiculo> listar() {
        return service.listar();
    }
}
