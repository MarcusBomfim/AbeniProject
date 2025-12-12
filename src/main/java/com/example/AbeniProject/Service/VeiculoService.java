package com.example.AbeniProject.Service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.AbeniProject.Models.Veiculo;
import com.example.AbeniProject.Repositories.VeiculoRepository;



@Service
public class VeiculoService {

    @Autowired
    private VeiculoRepository repo;

    public Veiculo salvar(Veiculo v) {
        return repo.save(v);
    }

    public List<Veiculo> listar() {
        return repo.findAll();
    }
}
