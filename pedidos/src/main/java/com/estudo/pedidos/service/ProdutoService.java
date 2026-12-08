package com.estudo.pedidos.service;

import com.estudo.pedidos.entity.*;
import com.estudo.pedidos.dto.*;
import com.estudo.pedidos.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
@Transactional
public class ProdutoService {
    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    public ProdutoResponse cadastrar(ProdutoRequest request) {
        Produto produto = new Produto();
        produto.setNome(request.nome());
        produto.setDescricao(request.descricao());
        produto.setEstoque(request.estoque());
        produto.setAtivo(request.ativo());
        return converter(repository.save(produto));
    }

    public List<ProdutoResponse> listar() {
        return repository.findAll().stream().map(this::converter).toList();
    }

    public ProdutoResponse buscar(Long id) {
        return converter(encontrar(id));
    }

    public Produto encontrar(Long id) {
        return repository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto inexistente"));
    }

    public ProdutoResponse converter(Produto produto) {
        return new ProdutoResponse(produto.getId(), produto.getNome(), produto.getDescricao(), produto.getEstoque(), produto.getAtivo());
    }
}
