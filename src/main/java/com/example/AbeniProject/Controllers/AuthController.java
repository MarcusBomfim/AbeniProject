package com.example.AbeniProject.Controllers;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.AbeniProject.Models.Usuario;
import com.example.AbeniProject.Repositories.UsuarioRepository;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    // ---- CADASTRAR USUÁRIO ----
    @PostMapping("/register")
    public Map<String, Object> register(@RequestBody Usuario user) {
        Map<String, Object> resp = new HashMap<>();

        // Verifica se o usuário já existe
        if (usuarioRepository.findByUsername(user.getUsername()) != null) {
            resp.put("error", "Usuário já existe.");
            return resp;
        }

        // Gera hash da senha recebida pelo campo transiente
        if (user.getPassword() == null || user.getPassword().isEmpty()) {
            resp.put("error", "Senha não pode ser vazia.");
            return resp;
        }
        String hash = BCrypt.hashpw(user.getPassword(), BCrypt.gensalt());
        user.setSenhaHash(hash);

        // Salva no banco
        usuarioRepository.save(user);

        resp.put("message", "Usuário criado com sucesso!");
        return resp;
    }

    // ---- LOGIN ----
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Usuario user) {
        Map<String, Object> resp = new HashMap<>();

        // Busca usuário pelo username
        Usuario usuarioDB = usuarioRepository.findByUsername(user.getUsername());
        if (usuarioDB == null) {
            resp.put("error", "Usuário não encontrado.");
            return resp;
        }

        // Verifica senha com o hash armazenado
        if (user.getPassword() == null || !BCrypt.checkpw(user.getPassword(), usuarioDB.getSenhaHash())) {
            resp.put("error", "Senha incorreta.");
            return resp;
        }

        resp.put("message", "Login realizado com sucesso!");
        resp.put("userId", usuarioDB.getId());

        return resp;
    }
}
