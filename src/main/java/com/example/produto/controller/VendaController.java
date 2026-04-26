package com.example.produto.controller;

import com.example.produto.client.ClienteClient;
import com.example.produto.client.ProdutoClient;
import com.example.produto.dto.ItemVendaResponse;
import com.example.produto.dto.VendaResponse;
import com.example.produto.model.ItemVenda;
import com.example.produto.model.Venda;
import com.example.produto.repository.VendaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/vendas")
public class VendaController {

    private final VendaRepository repository;
    private final ClienteClient clienteClient;
    private final ProdutoClient produtoClient;

    public VendaController(VendaRepository repository, ClienteClient clienteClient, ProdutoClient produtoClient){
        this.repository = repository;
        this.clienteClient = clienteClient;
        this.produtoClient = produtoClient;
    }

    @PostMapping
    public Venda vender(@RequestBody Venda venda){

        Object cliente = clienteClient.buscarCliente(venda.getClienteId());

        if(cliente == null){
            throw new RuntimeException("Cliente nao encontrado!");
        }
        return repository.save(venda);
    }

    @GetMapping("/{id}")
    public VendaResponse buscarVenda(@PathVariable String id){

        Venda venda = repository.findById(id).orElse(null);

        if(venda == null){
            throw new RuntimeException("Venda não encontrada");
        }

        VendaResponse response = new VendaResponse();
        response.setId(venda.getId());
        response.setClienteId(venda.getClienteId());

        List<ItemVendaResponse> itensResponse = new ArrayList<>();
        double total = 0;

        for(ItemVenda item : venda.getItens()){

            Object produto = produtoClient.buscarProduto(item.getProdutoId());

            double preco = 10;

            ItemVendaResponse itemResp = new ItemVendaResponse();
            itemResp.setProduto(item.getProdutoId());
            itemResp.setQuantidade(item.getQuantidade());
            itemResp.setPreco(preco);

            double subtotal = preco * item.getQuantidade();
            itemResp.setSubtotal(subtotal);

            total += subtotal;

            itensResponse.add(itemResp);
        }

        response.setItens(itensResponse);
        response.setTotal(total);

        return response;
    }

    @GetMapping("/cliente/{clienteId}")
    public List<Venda> listarPorCliente(@PathVariable String clienteId){
        return repository.findByClienteId(clienteId);
    }
}
