package br.com.ebac.ebac_modulo_59_compras.service;

import br.com.ebac.ebac_modulo_59_compras.requests.CompraRequest;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class ValidaCompraService {

    private final WebClient webClient;

    public ValidaCompraService(final WebClient webClient) {
        this.webClient = webClient;
    }

    @CircuitBreaker(name="efetuarCompra", fallbackMethod="fallbackCompra")
    @Retry(name="efetuarCompra", fallbackMethod="fallbackCompra")
    @RateLimiter(name="efetuarCompra", fallbackMethod="fallbackCompra")
    public Mono<Boolean> efetuarCompra(CompraRequest compraRequest) {

        return webClient.post()
                .uri("http://localhost:8083/bandeira-cartao/validar-compra")
                .bodyValue(compraRequest)
                .retrieve()
                .bodyToMono(Boolean.class);
    }

    public Mono<Boolean> fallbackCompra(CompraRequest compraRequest, Throwable throwable) {
        System.out.println("Erro: " + throwable.getMessage());
        System.out.println("Lidar com erro...");

        return Mono.just(false);
    }
}
