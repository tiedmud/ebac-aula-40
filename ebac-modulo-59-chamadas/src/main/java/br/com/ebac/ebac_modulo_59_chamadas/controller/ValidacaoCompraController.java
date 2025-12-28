package br.com.ebac.ebac_modulo_59_chamadas.controller;

import br.com.ebac.ebac_modulo_59_chamadas.requests.CompraRequest;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/bandeira-cartao")
public class ValidacaoCompraController {

    @PostMapping("/validar-compra")
    public Boolean validarCompra(@RequestBody CompraRequest compraRequest) {

        try {
            Thread.sleep(1000);
            if (compraRequest.getNumeroCartao().isEmpty()) {
                return false;
            }
            return true;
        } catch(Exception e) {
            return false;
        }
    }
}
