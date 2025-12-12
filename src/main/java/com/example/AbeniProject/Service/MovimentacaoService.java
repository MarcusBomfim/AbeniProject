package com.example.AbeniProject.Service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.AbeniProject.Models.Movimentacao;
import com.example.AbeniProject.Repositories.MovimentacaoRepository;

@Service
public class MovimentacaoService {

    @Autowired
    private MovimentacaoRepository repo;

    public Movimentacao salvar(Movimentacao m) {
        return repo.save(m);
    }

    public List<Movimentacao> listar() {
        return repo.findAll();
    }
}
