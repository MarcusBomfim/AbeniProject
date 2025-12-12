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

        if (usuarioRepository.findByUsername(user.getUsername()) != null) {
            resp.put("error", "Usuário já existe.");
            return resp;
        }

        String hash = BCrypt.hashpw(user.getPassword(), BCrypt.gensalt());
        user.setPassword(hash);

        usuarioRepository.save(user);

        resp.put("message", "Usuário criado com sucesso!");
        return resp;
    }

    // ---- LOGIN ----
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Usuario user) {
        Map<String, Object> resp = new HashMap<>();

        Usuario usuarioDB = usuarioRepository.findByUsername(user.getUsername());

        if (usuarioDB == null) {
            resp.put("error", "Usuário não encontrado.");
            return resp;
        }

        if (!BCrypt.checkpw(user.getPassword(), usuarioDB.getPassword())) {
            resp.put("error", "Senha incorreta.");
            return resp;
        }

        resp.put("message", "Login realizado com sucesso!");
        resp.put("userId", usuarioDB.getId());

        return resp;
    }
}
