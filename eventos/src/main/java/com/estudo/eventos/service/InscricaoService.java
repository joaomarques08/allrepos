package com.estudo.eventos.service;

import com.estudo.eventos.entity.*;
import com.estudo.eventos.dto.*;
import com.estudo.eventos.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
@Transactional
public class InscricaoService {
    private final InscricaoRepository repository;
    private final EventoService eventoService;

    public InscricaoService(InscricaoRepository repository, EventoService eventoService) {
        this.repository = repository;
        this.eventoService = eventoService;
    }

    public InscricaoResponse cadastrar(InscricaoRequest request) {
        Evento evento = eventoService.encontrar(request.eventoId());
        validar(request, evento, 0L); // ID zero: não há registro a ignorar
        Inscricao inscricao = new Inscricao();
        preencher(inscricao, request, evento);
        inscricao.setStatus(StatusInscricao.CONFIRMADA);
        return converter(repository.save(inscricao));
    }

    public List<InscricaoResponse> listar(Long eventoId, StatusInscricao status) {
        List<Inscricao> lista;
        if (eventoId != null && status != null) {
            lista = repository.findByEvento_IdAndStatus(eventoId, status);
        } else if (eventoId != null) {
            lista = repository.findByEvento_Id(eventoId);
        } else if (status != null) {
            lista = repository.findByStatus(status);
        } else {
            lista = repository.findAll();
        }
        return lista.stream().map(this::converter).toList();
    }

    public InscricaoResponse buscar(Long id) {
        return converter(encontrar(id));
    }

    public InscricaoResponse atualizar(Long id, InscricaoRequest request) {
        Inscricao inscricao = encontrar(id);
        if (!List.of(StatusInscricao.CONFIRMADA).contains(inscricao.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Status não permite atualização");
        }
        Evento evento = eventoService.encontrar(request.eventoId());
        validar(request, evento, id);
        preencher(inscricao, request, evento);
        // Não alteramos ID nem status no PUT.
        return converter(repository.save(inscricao));
    }

    public StatusResponse cancelar(Long id) {
        Inscricao inscricao = encontrar(id);
        if (!List.of(StatusInscricao.CONFIRMADA).contains(inscricao.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Transição de status inválida");
        }
        inscricao.setStatus(StatusInscricao.CANCELADA);
        inscricao = repository.save(inscricao);
        return new StatusResponse(inscricao.getId(), inscricao.getStatus());
    }

    private Inscricao encontrar(Long id) {
        return repository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Inscricao inexistente"));
    }

    // Regras compartilhadas entre POST e PUT.
    private void validar(InscricaoRequest request, Evento evento, Long ignorarId) {
        if (!evento.getAtivo()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Evento inativo");
        }
        long ocupacao = repository.contarOcupacao(evento.getId(),
                List.of(StatusInscricao.CONFIRMADA), ignorarId);
        if (ocupacao + request.quantidade() > evento.getCapacidade()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Disponibilidade insuficiente");
        }
    }

    private void preencher(Inscricao inscricao, InscricaoRequest request, Evento evento) {
        inscricao.setParticipante(request.participante());
        inscricao.setEmailParticipante(request.emailParticipante());
        inscricao.setQuantidade(request.quantidade());
        inscricao.setEvento(evento);
    }

    private InscricaoResponse converter(Inscricao inscricao) {
        return new InscricaoResponse(inscricao.getId(), inscricao.getParticipante(), inscricao.getEmailParticipante(), inscricao.getQuantidade(),
                inscricao.getStatus(), eventoService.converter(inscricao.getEvento()));
    }
}
