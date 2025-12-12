package com.example.AbeniProject.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.AbeniProject.Models.Carga;
import com.example.AbeniProject.Repositories.CargaRepository;
@Service
public class CargaService {

    @Autowired
    private CargaRepository repo;

    public Carga salvar(Carga c) {
        return repo.save(c);
    }

    public List<Carga> listar() {
        return repo.findAll();
    }
}
