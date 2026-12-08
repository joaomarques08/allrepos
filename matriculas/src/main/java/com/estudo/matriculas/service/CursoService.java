package com.estudo.matriculas.service;

import com.estudo.matriculas.entity.*;
import com.estudo.matriculas.dto.*;
import com.estudo.matriculas.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
@Transactional
public class CursoService {
    private final CursoRepository repository;

    public CursoService(CursoRepository repository) {
        this.repository = repository;
    }

    public CursoResponse cadastrar(CursoRequest request) {
        Curso curso = new Curso();
        curso.setNome(request.nome());
        curso.setTurno(request.turno());
        curso.setVagas(request.vagas());
        curso.setAtivo(request.ativo());
        return converter(repository.save(curso));
    }

    public List<CursoResponse> listar() {
        return repository.findAll().stream().map(this::converter).toList();
    }

    public CursoResponse buscar(Long id) {
        return converter(encontrar(id));
    }

    public Curso encontrar(Long id) {
        return repository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Curso inexistente"));
    }

    public CursoResponse converter(Curso curso) {
        return new CursoResponse(curso.getId(), curso.getNome(), curso.getTurno(), curso.getVagas(), curso.getAtivo());
    }
}
