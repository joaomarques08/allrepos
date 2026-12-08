package com.estudo.estoque.service;

import com.estudo.estoque.entity.*;
import com.estudo.estoque.dto.*;
import com.estudo.estoque.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
@Transactional
public class MovimentacaoService {
    private final MovimentacaoRepository repository;
    private final ProdutoService produtoService;

    public MovimentacaoService(MovimentacaoRepository repository, ProdutoService produtoService) {
        this.repository = repository;
        this.produtoService = produtoService;
    }

    public MovimentacaoResponse cadastrar(MovimentacaoRequest request) {
        Produto produto = produtoService.encontrar(request.produtoId());
        validar(produto);
        Movimentacao movimentacao = new Movimentacao();
        aplicar(produto, efeito(request.tipo(), request.quantidade()));
        preencher(movimentacao, request, produto);
        movimentacao.setStatus(StatusMovimentacao.REGISTRADA);
        return converter(repository.save(movimentacao));
    }

    public List<MovimentacaoResponse> listar(Long produtoId, StatusMovimentacao status) {
        List<Movimentacao> lista;
        if (produtoId != null && status != null) {
            lista = repository.findByProduto_IdAndStatus(produtoId, status);
        } else if (produtoId != null) {
            lista = repository.findByProduto_Id(produtoId);
        } else if (status != null) {
            lista = repository.findByStatus(status);
        } else {
            lista = repository.findAll();
        }
        return lista.stream().map(this::converter).toList();
    }

    public MovimentacaoResponse buscar(Long id) {
        return converter(encontrar(id));
    }

    public MovimentacaoResponse atualizar(Long id, MovimentacaoRequest request) {
        Movimentacao movimentacao = encontrar(id);
        if (!List.of(StatusMovimentacao.REGISTRADA).contains(movimentacao.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Status não permite atualização");
        }
        Produto produto = produtoService.encontrar(request.produtoId());
        validar(produto);
        // Se for o mesmo produto, verifica o saldo final sem efeito intermediário.
        long anterior = efeito(movimentacao.getTipo(), movimentacao.getQuantidade());
        long novo = efeito(request.tipo(), request.quantidade());
        if (movimentacao.getProduto().getId().equals(produto.getId())) {
            aplicar(produto, novo - anterior);
        } else {
            aplicar(movimentacao.getProduto(), -anterior);
            aplicar(produto, novo);
        }
        preencher(movimentacao, request, produto);
        // Não alteramos ID nem status no PUT.
        return converter(repository.save(movimentacao));
    }

    public StatusResponse cancelar(Long id) {
        Movimentacao movimentacao = encontrar(id);
        if (!List.of(StatusMovimentacao.REGISTRADA).contains(movimentacao.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Transição de status inválida");
        }
        aplicar(movimentacao.getProduto(), -efeito(movimentacao.getTipo(), movimentacao.getQuantidade()));
        movimentacao.setStatus(StatusMovimentacao.CANCELADA);
        movimentacao = repository.save(movimentacao);
        return new StatusResponse(movimentacao.getId(), movimentacao.getStatus());
    }

    private Movimentacao encontrar(Long id) {
        return repository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Movimentacao inexistente"));
    }

    // Regras compartilhadas entre POST e PUT.
    private void validar(Produto produto) {
        if (!produto.getAtivo()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Produto inativo");
        }
    }

    private long efeito(TipoMovimentacao tipo, int quantidade) {
        return tipo == TipoMovimentacao.ENTRADA ? quantidade : -(long) quantidade;
    }

    // A transação garante rollback se qualquer alteração falhar.
    private void aplicar(Produto produto, long delta) {
        long saldo = produto.getEstoque() + delta;
        if (saldo < 0 || saldo > Integer.MAX_VALUE) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Saldo inválido");
        }
        produto.setEstoque((int) saldo);
    }

    private void preencher(Movimentacao movimentacao, MovimentacaoRequest request, Produto produto) {
        movimentacao.setTipo(request.tipo());
        movimentacao.setQuantidade(request.quantidade());
        movimentacao.setDataMovimentacao(request.dataMovimentacao());
        movimentacao.setMotivo(request.motivo());
        movimentacao.setProduto(produto);
    }

    private MovimentacaoResponse converter(Movimentacao movimentacao) {
        return new MovimentacaoResponse(movimentacao.getId(), movimentacao.getTipo(), movimentacao.getQuantidade(), movimentacao.getDataMovimentacao(), movimentacao.getMotivo(),
                movimentacao.getStatus(), produtoService.converter(movimentacao.getProduto()));
    }
}
