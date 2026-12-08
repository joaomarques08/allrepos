package com.estudo.locadora.service;

import com.estudo.locadora.entity.*;
import com.estudo.locadora.dto.*;
import com.estudo.locadora.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
@Transactional
public class LocacaoService {
    private final LocacaoRepository repository;
    private final VeiculoService veiculoService;

    public LocacaoService(LocacaoRepository repository, VeiculoService veiculoService) {
        this.repository = repository;
        this.veiculoService = veiculoService;
    }

    public LocacaoResponse cadastrar(LocacaoRequest request) {
        Veiculo veiculo = veiculoService.encontrar(request.veiculoId());
        validar(request, veiculo, 0L); // ID zero: não há registro a ignorar
        Locacao locacao = new Locacao();
        preencher(locacao, request, veiculo);
        locacao.setStatus(StatusLocacao.ATIVA);
        return converter(repository.save(locacao));
    }

    public List<LocacaoResponse> listar(Long veiculoId, StatusLocacao status) {
        List<Locacao> lista;
        if (veiculoId != null && status != null) {
            lista = repository.findByVeiculo_IdAndStatus(veiculoId, status);
        } else if (veiculoId != null) {
            lista = repository.findByVeiculo_Id(veiculoId);
        } else if (status != null) {
            lista = repository.findByStatus(status);
        } else {
            lista = repository.findAll();
        }
        return lista.stream().map(this::converter).toList();
    }

    public LocacaoResponse buscar(Long id) {
        return converter(encontrar(id));
    }

    public LocacaoResponse atualizar(Long id, LocacaoRequest request) {
        Locacao locacao = encontrar(id);
        if (!List.of(StatusLocacao.ATIVA).contains(locacao.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Status não permite atualização");
        }
        Veiculo veiculo = veiculoService.encontrar(request.veiculoId());
        validar(request, veiculo, id);
        preencher(locacao, request, veiculo);
        // Não alteramos ID nem status no PUT.
        return converter(repository.save(locacao));
    }

    public StatusResponse cancelar(Long id) {
        Locacao locacao = encontrar(id);
        if (!List.of(StatusLocacao.ATIVA).contains(locacao.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Transição de status inválida");
        }
        locacao.setStatus(StatusLocacao.CANCELADA);
        locacao = repository.save(locacao);
        return new StatusResponse(locacao.getId(), locacao.getStatus());
    }

    public StatusResponse finalizar(Long id) {
        Locacao locacao = encontrar(id);
        if (!List.of(StatusLocacao.ATIVA).contains(locacao.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Transição de status inválida");
        }
        locacao.setStatus(StatusLocacao.FINALIZADA);
        locacao = repository.save(locacao);
        return new StatusResponse(locacao.getId(), locacao.getStatus());
    }

    private Locacao encontrar(Long id) {
        return repository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Locacao inexistente"));
    }

    // Regras compartilhadas entre POST e PUT.
    private void validar(LocacaoRequest request, Veiculo veiculo, Long ignorarId) {
        if (!veiculo.getAtivo()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Veiculo inativo");
        }
        if (!request.dataInicio().isBefore(request.dataFim())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Período inválido");
        }
        if (repository.contarConflitos(veiculo.getId(), StatusLocacao.ATIVA,
                request.dataInicio(), request.dataFim(), ignorarId) > 0) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Conflito de períodos");
        }
    }

    private void preencher(Locacao locacao, LocacaoRequest request, Veiculo veiculo) {
        locacao.setCliente(request.cliente());
        locacao.setEmailCliente(request.emailCliente());
        locacao.setDataInicio(request.dataInicio());
        locacao.setDataFim(request.dataFim());
        locacao.setVeiculo(veiculo);
    }

    private LocacaoResponse converter(Locacao locacao) {
        return new LocacaoResponse(locacao.getId(), locacao.getCliente(), locacao.getEmailCliente(), locacao.getDataInicio(), locacao.getDataFim(),
                locacao.getStatus(), veiculoService.converter(locacao.getVeiculo()));
    }
}
