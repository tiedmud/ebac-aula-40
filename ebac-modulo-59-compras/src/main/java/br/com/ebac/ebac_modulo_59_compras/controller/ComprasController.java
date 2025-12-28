package br.com.ebac.ebac_modulo_59_compras.controller;


import br.com.ebac.ebac_modulo_59_compras.requests.CompraRequest;
import br.com.ebac.ebac_modulo_59_compras.service.ValidaCompraService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.Optional;
import java.util.concurrent.TimeoutException;

@RestController
@RequestMapping("/compras")
public class ComprasController {
    private final ValidaCompraService service;

    public ComprasController(final ValidaCompraService service) {
        this.service = service;
    }

    @PostMapping("/efetuar")
    public ResponseEntity<?> efetuarCompra(@RequestBody CompraRequest compraRequest) {
        service.efetuarCompra(compraRequest).subscribe(resultado -> {
            System.out.println("Compra efetuada: " + resultado);
        });

        return ResponseEntity.ok("Sua compra está sendo processada. Em breve você receberá um SMS de atualização.");

        //Boolean compraValidada = restTemplate.postForObject("http://localhost:8083/bandeira-cartao/validar-compra", compraRequest, Boolean.class);

        //return Optional.ofNullable(compraValidada).map(c -> c ? ResponseEntity.status(HttpStatus.OK).body("Compra efetuada.") :
        //        ResponseEntity.status(HttpStatus.PAYMENT_REQUIRED).body("Erro ao processar pagamento."))
        //        .orElseGet(() -> ResponseEntity.status(HttpStatus.PAYMENT_REQUIRED).body("Pagamento indisponível, tente mais tarde."));
    }

    private void tratarErroChamada() {
        System.out.println("Lidando com erro na chamada...");
    }

    private void inscreverCompraValidada(Mono<Boolean> compraValidadaMono) {
        compraValidadaMono.subscribe(compraEfetivada -> {
            if (compraEfetivada) {
                System.out.println("Enviar SMS com mensagem positiva para o cliente...");
            } else {
                System.out.println("Enviar SMS com mensagem negativa para o cliente...");
            }
        });
    }
}
