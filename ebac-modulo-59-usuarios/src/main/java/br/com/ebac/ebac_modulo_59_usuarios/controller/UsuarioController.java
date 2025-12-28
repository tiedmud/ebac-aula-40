package br.com.ebac.ebac_modulo_59_usuarios.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    private Map<String, String> usuariosLogados = Map.of("1", "user_ebac_1");

    @GetMapping("/{id}")
    public ResponseEntity<String> validarUsuarioLogado(@PathVariable String id) {

        return Optional.ofNullable(usuariosLogados.get(id))
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Usuário não logado."));
    }
}
