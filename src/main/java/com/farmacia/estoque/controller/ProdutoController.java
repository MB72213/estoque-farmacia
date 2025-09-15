package com.farmacia.estoque.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.farmacia.estoque.model.ProdutoFarmaceutico;
import com.farmacia.estoque.repository.ProdutoRepository;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoRepository produtoRepository;

    @PostMapping
    public ProdutoFarmaceutico criarProduto(@RequestBody ProdutoFarmaceutico produto) {
        return produtoRepository.save(produto);
    }

    @GetMapping
    public List<ProdutoFarmaceutico> listarProdutos() {
        return produtoRepository.findAll();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProdutoFarmaceutico> atualizarProduto(@PathVariable Long id, @RequestBody ProdutoFarmaceutico produtoDetalhes) {
        return produtoRepository.findById(id)
                .map(produto -> {
                    produto.setNome(produtoDetalhes.getNome());
                    produto.setQuantidade(produtoDetalhes.getQuantidade());
                    //... outros campos
                    return ResponseEntity.ok(produtoRepository.save(produto));
                }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProduto(@PathVariable Long id) {
        if (!produtoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        produtoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}