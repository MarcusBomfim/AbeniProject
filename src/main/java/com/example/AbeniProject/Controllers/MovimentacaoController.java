package com.example.AbeniProject.Controllers;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.AbeniProject.Models.Movimentacao;
import com.example.AbeniProject.Repositories.CargaRepository;
import com.example.AbeniProject.Repositories.VeiculoRepository;
import com.example.AbeniProject.Service.MovimentacaoService;

@RestController
@RequestMapping("/api/movimentacoes")
@CrossOrigin("*")
public class MovimentacaoController {

    @Autowired
    private MovimentacaoService service;

    @Autowired
    private VeiculoRepository veiculoRepository;

    @Autowired
    private CargaRepository cargaRepository;

    @PostMapping
    public Movimentacao criar(@RequestBody Movimentacao m) {

        m.setVeiculo(
            veiculoRepository.findById(m.getVeiculo().getId())
            .orElseThrow()
        );

        m.setCarga(
            cargaRepository.findById(m.getCarga().getId())
            .orElseThrow()
        );

        return service.salvar(m);
    }

    @GetMapping
    public List<Movimentacao> listar() {
        return service.listar();
    }
}
