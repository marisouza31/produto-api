package com.example.produto.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "produto-api", url = "http://localhost:8082")
public interface ProdutoClient {

    @GetMapping("/produtos/{id}")
    Object buscarProduto(@PathVariable String id);
}
