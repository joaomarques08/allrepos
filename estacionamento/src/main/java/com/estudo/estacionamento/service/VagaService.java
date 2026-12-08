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
public class VagaService {
    private final VagaRepository repository;

    public VagaService(VagaRepository repository) {
        this.repository = repository;
    }

    public VagaResponse cadastrar(VagaRequest request) {
        Vaga vaga = new Vaga();
        vaga.setNumero(request.numero());
        vaga.setSetor(request.setor());
        vaga.setAtivo(request.ativo());
        return converter(repository.save(vaga));
    }

    public List<VagaResponse> listar() {
        return repository.findAll().stream().map(this::converter).toList();
    }

    public VagaResponse buscar(Long id) {
        return converter(encontrar(id));
    }

    public Vaga encontrar(Long id) {
        return repository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Vaga inexistente"));
    }

    public VagaResponse converter(Vaga vaga) {
        return new VagaResponse(vaga.getId(), vaga.getNumero(), vaga.getSetor(), vaga.getAtivo());
    }
}
