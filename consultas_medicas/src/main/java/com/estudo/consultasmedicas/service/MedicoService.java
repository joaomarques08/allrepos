package com.estudo.consultasmedicas.service;

import com.estudo.consultasmedicas.entity.*;
import com.estudo.consultasmedicas.dto.*;
import com.estudo.consultasmedicas.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
@Transactional
public class MedicoService {
    private final MedicoRepository repository;

    public MedicoService(MedicoRepository repository) {
        this.repository = repository;
    }

    public MedicoResponse cadastrar(MedicoRequest request) {
        Medico medico = new Medico();
        medico.setNome(request.nome());
        medico.setEspecialidade(request.especialidade());
        medico.setAtivo(request.ativo());
        return converter(repository.save(medico));
    }

    public List<MedicoResponse> listar() {
        return repository.findAll().stream().map(this::converter).toList();
    }

    public MedicoResponse buscar(Long id) {
        return converter(encontrar(id));
    }

    public Medico encontrar(Long id) {
        return repository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Medico inexistente"));
    }

    public MedicoResponse converter(Medico medico) {
        return new MedicoResponse(medico.getId(), medico.getNome(), medico.getEspecialidade(), medico.getAtivo());
    }
}
