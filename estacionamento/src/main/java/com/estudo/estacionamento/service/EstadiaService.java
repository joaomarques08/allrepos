package com.estudo.estacionamento.service;

import com.estudo.estacionamento.entity.*;
import com.estudo.estacionamento.dto.*;
import com.estudo.estacionamento.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
@Transactional
public class EstadiaService {
    private final EstadiaRepository repository;
    private final VagaService vagaService;

    public EstadiaService(EstadiaRepository repository, VagaService vagaService) {
        this.repository = repository;
        this.vagaService = vagaService;
    }

    public EstadiaResponse cadastrar(EstadiaRequest request) {
        Vaga vaga = vagaService.encontrar(request.vagaId());
        validar(request, vaga, 0L); // ID zero: não há registro a ignorar
        Estadia estadia = new Estadia();
        preencher(estadia, request, vaga);
        estadia.setStatus(StatusEstadia.ATIVA);
        return converter(repository.save(estadia));
    }

    public List<EstadiaResponse> listar(Long vagaId, StatusEstadia status) {
        List<Estadia> lista;
        if (vagaId != null && status != null) {
            lista = repository.findByVaga_IdAndStatus(vagaId, status);
        } else if (vagaId != null) {
            lista = repository.findByVaga_Id(vagaId);
        } else if (status != null) {
            lista = repository.findByStatus(status);
        } else {
            lista = repository.findAll();
        }
        return lista.stream().map(this::converter).toList();
    }

    public EstadiaResponse buscar(Long id) {
        return converter(encontrar(id));
    }

    public EstadiaResponse atualizar(Long id, EstadiaRequest request) {
        Estadia estadia = encontrar(id);
        if (!List.of(StatusEstadia.ATIVA).contains(estadia.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Status não permite atualização");
        }
        Vaga vaga = vagaService.encontrar(request.vagaId());
        validar(request, vaga, id);
        preencher(estadia, request, vaga);
        // Não alteramos ID nem status no PUT.
        return converter(repository.save(estadia));
    }

    public StatusResponse finalizar(Long id) {
        Estadia estadia = encontrar(id);
        if (!List.of(StatusEstadia.ATIVA).contains(estadia.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Transição de status inválida");
        }
        estadia.setStatus(StatusEstadia.FINALIZADA);
        estadia = repository.save(estadia);
        return new StatusResponse(estadia.getId(), estadia.getStatus());
    }

    public StatusResponse cancelar(Long id) {
        Estadia estadia = encontrar(id);
        if (!List.of(StatusEstadia.ATIVA).contains(estadia.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Transição de status inválida");
        }
        estadia.setStatus(StatusEstadia.CANCELADA);
        estadia = repository.save(estadia);
        return new StatusResponse(estadia.getId(), estadia.getStatus());
    }

    private Estadia encontrar(Long id) {
        return repository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Estadia inexistente"));
    }

    // Regras compartilhadas entre POST e PUT.
    private void validar(EstadiaRequest request, Vaga vaga, Long ignorarId) {
        if (!vaga.getAtivo()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Vaga inativo");
        }
        if (!request.dataHoraEntrada().isBefore(request.dataHoraSaida())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Período inválido");
        }
        if (repository.contarConflitos(vaga.getId(), StatusEstadia.ATIVA,
                request.dataHoraEntrada(), request.dataHoraSaida(), ignorarId) > 0) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Conflito de períodos");
        }
    }

    private void preencher(Estadia estadia, EstadiaRequest request, Vaga vaga) {
        estadia.setPlaca(request.placa());
        estadia.setResponsavel(request.responsavel());
        estadia.setDataHoraEntrada(request.dataHoraEntrada());
        estadia.setDataHoraSaida(request.dataHoraSaida());
        estadia.setVaga(vaga);
    }

    private EstadiaResponse converter(Estadia estadia) {
        return new EstadiaResponse(estadia.getId(), estadia.getPlaca(), estadia.getResponsavel(), estadia.getDataHoraEntrada(), estadia.getDataHoraSaida(),
                estadia.getStatus(), vagaService.converter(estadia.getVaga()));
    }
}
