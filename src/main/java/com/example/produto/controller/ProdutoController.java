package com.example.produto.controller;

import com.example.produto.model.Produto;
import com.example.produto.repository.ProdutoRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoRepository repository;

    public ProdutoController(ProdutoRepository repository){
        this.repository = repository;
    }

    @PostMapping
    public Produto criar(@RequestBody Produto produto){
        return repository.save(produto);
    }

    @GetMapping
    public List<Produto> listar(){
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Produto buscar(@PathVariable String id){
        return repository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Produto atualizar(@PathVariable String id, @RequestBody Produto produto){
        produto.setId(id);
        return  repository.save(produto);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable String id){
        repository.deleteById(id);
    }
}
