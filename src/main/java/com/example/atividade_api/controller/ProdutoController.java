package com.example.atividade_api.controller;

import com.example.atividade_api.model.Produto;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

    @RestController
    @RequestMapping("/produtos")
    public class ProdutoController {

        private List<Produto> produtos = new ArrayList<>();

        // construtor com dados estáticos
        public ProdutoController() {
            produtos.add(new Produto(1, "Mouse", 99.90));
            produtos.add(new Produto(2, "Teclado", 199.00));
        }

        // POST - cria um novo produto
        @PostMapping
        public Produto criarProduto(@RequestBody Produto produto) {
            produtos.add(produto);
            return produto;
        }

        // GET - busca todos
        @GetMapping
        public List<Produto> listarProdutos() {
            return produtos;
        }

        // GET - busca por ID
        @GetMapping("/{id}")
        public Produto buscarPorId(@PathVariable int id) {
            return produtos.stream()
                    .filter(p -> p.getId() == id)
                    .findFirst()
                    .orElse(null);
        }

        // GET - busca por nome (query)
        @GetMapping("/buscar")
        public List<Produto> buscarPorNome(@RequestParam String nome) {
            return produtos.stream()
                    .filter(p -> p.getNome().toLowerCase().contains(nome.toLowerCase()))
                    .collect(Collectors.toList());
        }

        // DELETE - remove produto por ID
        @DeleteMapping("/{id}")
        public String deletarProduto(@PathVariable int id) {
            boolean removido = produtos.removeIf(p -> p.getId() == id);
            if (removido) {
                return "O produto foi removido com sucesso.";
            } else {
                return "O produto não foi encontrado.";
            }
        }
    }
