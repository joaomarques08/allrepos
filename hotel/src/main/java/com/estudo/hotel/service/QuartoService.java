package com.estudo.hotel.service;

import com.estudo.hotel.entity.*;
import com.estudo.hotel.dto.*;
import com.estudo.hotel.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
@Transactional
public class QuartoService {
    private final QuartoRepository repository;

    public QuartoService(QuartoRepository repository) {
        this.repository = repository;
    }

    public QuartoResponse cadastrar(QuartoRequest request) {
        Quarto quarto = new Quarto();
        quarto.setNumero(request.numero());
        quarto.setCategoria(request.categoria());
        quarto.setCapacidade(request.capacidade());
        quarto.setAtivo(request.ativo());
        return converter(repository.save(quarto));
    }

    public List<QuartoResponse> listar() {
        return repository.findAll().stream().map(this::converter).toList();
    }

    public QuartoResponse buscar(Long id) {
        return converter(encontrar(id));
    }

    public Quarto encontrar(Long id) {
        return repository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Quarto inexistente"));
    }

    public QuartoResponse converter(Quarto quarto) {
        return new QuartoResponse(quarto.getId(), quarto.getNumero(), quarto.getCategoria(), quarto.getCapacidade(), quarto.getAtivo());
    }
}
