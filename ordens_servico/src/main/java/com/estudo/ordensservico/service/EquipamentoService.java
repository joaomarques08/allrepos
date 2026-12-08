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
public class EquipamentoService {
    private final EquipamentoRepository repository;

    public EquipamentoService(EquipamentoRepository repository) {
        this.repository = repository;
    }

    public EquipamentoResponse cadastrar(EquipamentoRequest request) {
        Equipamento equipamento = new Equipamento();
        equipamento.setNome(request.nome());
        equipamento.setLocalizacao(request.localizacao());
        equipamento.setAtivo(request.ativo());
        return converter(repository.save(equipamento));
    }

    public List<EquipamentoResponse> listar() {
        return repository.findAll().stream().map(this::converter).toList();
    }

    public EquipamentoResponse buscar(Long id) {
        return converter(encontrar(id));
    }

    public Equipamento encontrar(Long id) {
        return repository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Equipamento inexistente"));
    }

    public EquipamentoResponse converter(Equipamento equipamento) {
        return new EquipamentoResponse(equipamento.getId(), equipamento.getNome(), equipamento.getLocalizacao(), equipamento.getAtivo());
    }
}
