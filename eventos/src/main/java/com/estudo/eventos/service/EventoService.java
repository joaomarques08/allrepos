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
public class EventoService {
    private final EventoRepository repository;

    public EventoService(EventoRepository repository) {
        this.repository = repository;
    }

    public EventoResponse cadastrar(EventoRequest request) {
        Evento evento = new Evento();
        evento.setNome(request.nome());
        evento.setDataEvento(request.dataEvento());
        evento.setCapacidade(request.capacidade());
        evento.setAtivo(request.ativo());
        return converter(repository.save(evento));
    }

    public List<EventoResponse> listar() {
        return repository.findAll().stream().map(this::converter).toList();
    }

    public EventoResponse buscar(Long id) {
        return converter(encontrar(id));
    }

    public Evento encontrar(Long id) {
        return repository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Evento inexistente"));
    }

    public EventoResponse converter(Evento evento) {
        return new EventoResponse(evento.getId(), evento.getNome(), evento.getDataEvento(), evento.getCapacidade(), evento.getAtivo());
    }
}
