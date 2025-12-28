package br.com.ebac.ebac_modulo_59_orquestrador.controller;

import br.com.ebac.ebac_modulo_59_orquestrador.requests.CompraRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.Objects;

@RestController
@RequestMapping("/orquestra")
public class OrquestadorController {
    private final RestTemplate restTemplate;

    public OrquestadorController(final RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @PostMapping("/{id}")
    public ResponseEntity<?> orquestraServicos(@PathVariable String id, @RequestBody CompraRequest compraRequest) {
        ResponseEntity<String> usuarioResponse = restTemplate.getForEntity("http://localhost:8081/usuarios/" + id, String.class);

        if (isResponseOk(usuarioResponse)) {
            return restTemplate.postForEntity("http://localhost:8082/compras/efetuar", compraRequest, String.class);
        }

        return usuarioResponse;
    }

    private boolean isResponseOk(ResponseEntity<String> usuarioResponse) {
        return Objects.nonNull(usuarioResponse) && usuarioResponse.getStatusCode().is2xxSuccessful();
    }
}
