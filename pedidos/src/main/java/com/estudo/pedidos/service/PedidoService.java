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
public class PedidoService {
    private final PedidoRepository repository;
    private final ProdutoService produtoService;

    public PedidoService(PedidoRepository repository, ProdutoService produtoService) {
        this.repository = repository;
        this.produtoService = produtoService;
    }

    public PedidoResponse cadastrar(PedidoRequest request) {
        Produto produto = produtoService.encontrar(request.produtoId());
        validar(request, produto, 0L); // ID zero: não há registro a ignorar
        Pedido pedido = new Pedido();
        preencher(pedido, request, produto);
        pedido.setStatus(StatusPedido.PENDENTE);
        return converter(repository.save(pedido));
    }

    public List<PedidoResponse> listar(Long produtoId, StatusPedido status) {
        List<Pedido> lista;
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

    public PedidoResponse buscar(Long id) {
        return converter(encontrar(id));
    }

    public PedidoResponse atualizar(Long id, PedidoRequest request) {
        Pedido pedido = encontrar(id);
        if (!List.of(StatusPedido.PENDENTE).contains(pedido.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Status não permite atualização");
        }
        Produto produto = produtoService.encontrar(request.produtoId());
        validar(request, produto, id);
        preencher(pedido, request, produto);
        // Não alteramos ID nem status no PUT.
        return converter(repository.save(pedido));
    }

    public StatusResponse finalizar(Long id) {
        Pedido pedido = encontrar(id);
        if (!List.of(StatusPedido.PENDENTE).contains(pedido.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Transição de status inválida");
        }
        pedido.setStatus(StatusPedido.FINALIZADO);
        pedido = repository.save(pedido);
        return new StatusResponse(pedido.getId(), pedido.getStatus());
    }

    public StatusResponse cancelar(Long id) {
        Pedido pedido = encontrar(id);
        if (!List.of(StatusPedido.PENDENTE).contains(pedido.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Transição de status inválida");
        }
        pedido.setStatus(StatusPedido.CANCELADO);
        pedido = repository.save(pedido);
        return new StatusResponse(pedido.getId(), pedido.getStatus());
    }

    private Pedido encontrar(Long id) {
        return repository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido inexistente"));
    }

    // Regras compartilhadas entre POST e PUT.
    private void validar(PedidoRequest request, Produto produto, Long ignorarId) {
        if (!produto.getAtivo()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Produto inativo");
        }
        long ocupacao = repository.contarOcupacao(produto.getId(),
                List.of(StatusPedido.PENDENTE, StatusPedido.FINALIZADO), ignorarId);
        if (ocupacao + request.quantidade() > produto.getEstoque()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Disponibilidade insuficiente");
        }
    }

    private void preencher(Pedido pedido, PedidoRequest request, Produto produto) {
        pedido.setCliente(request.cliente());
        pedido.setEmailCliente(request.emailCliente());
        pedido.setQuantidade(request.quantidade());
        pedido.setDataPedido(request.dataPedido());
        pedido.setProduto(produto);
    }

    private PedidoResponse converter(Pedido pedido) {
        return new PedidoResponse(pedido.getId(), pedido.getCliente(), pedido.getEmailCliente(), pedido.getQuantidade(), pedido.getDataPedido(),
                pedido.getStatus(), produtoService.converter(pedido.getProduto()));
    }
}
