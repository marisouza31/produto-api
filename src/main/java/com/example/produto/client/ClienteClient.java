package com.example.produto.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "cliente-api", url = "http://localhost:8081")
public interface ClienteClient {

    @GetMapping("/clientes/{id}")
    Object buscarCliente(@PathVariable String id);
}
