package com.estudo.ordensservico.service;

import com.estudo.ordensservico.entity.*;
import com.estudo.ordensservico.dto.*;
import com.estudo.ordensservico.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
@Transactional
public class OrdemServicoService {
    private final OrdemServicoRepository repository;
    private final EquipamentoService equipamentoService;

    public OrdemServicoService(OrdemServicoRepository repository, EquipamentoService equipamentoService) {
        this.repository = repository;
        this.equipamentoService = equipamentoService;
    }

    public OrdemServicoResponse cadastrar(OrdemServicoRequest request) {
        Equipamento equipamento = equipamentoService.encontrar(request.equipamentoId());
        validar(request, equipamento, 0L); // ID zero: não há registro a ignorar
        OrdemServico ordemServico = new OrdemServico();
        preencher(ordemServico, request, equipamento);
        ordemServico.setStatus(StatusOrdemServico.ABERTA);
        return converter(repository.save(ordemServico));
    }

    public List<OrdemServicoResponse> listar(Long equipamentoId, StatusOrdemServico status) {
        List<OrdemServico> lista;
        if (equipamentoId != null && status != null) {
            lista = repository.findByEquipamento_IdAndStatus(equipamentoId, status);
        } else if (equipamentoId != null) {
            lista = repository.findByEquipamento_Id(equipamentoId);
        } else if (status != null) {
            lista = repository.findByStatus(status);
        } else {
            lista = repository.findAll();
        }
        return lista.stream().map(this::converter).toList();
    }

    public OrdemServicoResponse buscar(Long id) {
        return converter(encontrar(id));
    }

    public OrdemServicoResponse atualizar(Long id, OrdemServicoRequest request) {
        OrdemServico ordemServico = encontrar(id);
        if (!List.of(StatusOrdemServico.ABERTA, StatusOrdemServico.EM_ANDAMENTO).contains(ordemServico.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Status não permite atualização");
        }
        Equipamento equipamento = equipamentoService.encontrar(request.equipamentoId());
        validar(request, equipamento, id);
        preencher(ordemServico, request, equipamento);
        // Não alteramos ID nem status no PUT.
        return converter(repository.save(ordemServico));
    }

    public StatusResponse iniciar(Long id) {
        OrdemServico ordemServico = encontrar(id);
        if (!List.of(StatusOrdemServico.ABERTA).contains(ordemServico.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Transição de status inválida");
        }
        ordemServico.setStatus(StatusOrdemServico.EM_ANDAMENTO);
        ordemServico = repository.save(ordemServico);
        return new StatusResponse(ordemServico.getId(), ordemServico.getStatus());
    }

    public StatusResponse concluir(Long id) {
        OrdemServico ordemServico = encontrar(id);
        if (!List.of(StatusOrdemServico.EM_ANDAMENTO).contains(ordemServico.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Transição de status inválida");
        }
        ordemServico.setStatus(StatusOrdemServico.CONCLUIDA);
        ordemServico = repository.save(ordemServico);
        return new StatusResponse(ordemServico.getId(), ordemServico.getStatus());
    }

    public StatusResponse cancelar(Long id) {
        OrdemServico ordemServico = encontrar(id);
        if (!List.of(StatusOrdemServico.ABERTA, StatusOrdemServico.EM_ANDAMENTO).contains(ordemServico.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Transição de status inválida");
        }
        ordemServico.setStatus(StatusOrdemServico.CANCELADA);
        ordemServico = repository.save(ordemServico);
        return new StatusResponse(ordemServico.getId(), ordemServico.getStatus());
    }

    private OrdemServico encontrar(Long id) {
        return repository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "OrdemServico inexistente"));
    }

    // Regras compartilhadas entre POST e PUT.
    private void validar(OrdemServicoRequest request, Equipamento equipamento, Long ignorarId) {
        if (!equipamento.getAtivo()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Equipamento inativo");
        }
        long ocupacao = repository.contarOcupacao(equipamento.getId(),
                List.of(StatusOrdemServico.ABERTA, StatusOrdemServico.EM_ANDAMENTO), ignorarId);
        if (ocupacao + 1 > 1) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Disponibilidade insuficiente");
        }
    }

    private void preencher(OrdemServico ordemServico, OrdemServicoRequest request, Equipamento equipamento) {
        ordemServico.setResponsavel(request.responsavel());
        ordemServico.setDescricao(request.descricao());
        ordemServico.setDataAbertura(request.dataAbertura());
        ordemServico.setEquipamento(equipamento);
    }

    private OrdemServicoResponse converter(OrdemServico ordemServico) {
        return new OrdemServicoResponse(ordemServico.getId(), ordemServico.getResponsavel(), ordemServico.getDescricao(), ordemServico.getDataAbertura(),
                ordemServico.getStatus(), equipamentoService.converter(ordemServico.getEquipamento()));
    }
}
