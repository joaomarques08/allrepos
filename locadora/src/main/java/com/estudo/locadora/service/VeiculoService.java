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
public class VeiculoService {
    private final VeiculoRepository repository;

    public VeiculoService(VeiculoRepository repository) {
        this.repository = repository;
    }

    public VeiculoResponse cadastrar(VeiculoRequest request) {
        Veiculo veiculo = new Veiculo();
        veiculo.setPlaca(request.placa());
        veiculo.setModelo(request.modelo());
        veiculo.setAtivo(request.ativo());
        return converter(repository.save(veiculo));
    }

    public List<VeiculoResponse> listar() {
        return repository.findAll().stream().map(this::converter).toList();
    }

    public VeiculoResponse buscar(Long id) {
        return converter(encontrar(id));
    }

    public Veiculo encontrar(Long id) {
        return repository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Veiculo inexistente"));
    }

    public VeiculoResponse converter(Veiculo veiculo) {
        return new VeiculoResponse(veiculo.getId(), veiculo.getPlaca(), veiculo.getModelo(), veiculo.getAtivo());
    }
}
