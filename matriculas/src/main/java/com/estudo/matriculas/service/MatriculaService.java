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
public class MatriculaService {
    private final MatriculaRepository repository;
    private final CursoService cursoService;

    public MatriculaService(MatriculaRepository repository, CursoService cursoService) {
        this.repository = repository;
        this.cursoService = cursoService;
    }

    public MatriculaResponse cadastrar(MatriculaRequest request) {
        Curso curso = cursoService.encontrar(request.cursoId());
        validar(request, curso, 0L); // ID zero: não há registro a ignorar
        Matricula matricula = new Matricula();
        preencher(matricula, request, curso);
        matricula.setStatus(StatusMatricula.ATIVA);
        return converter(repository.save(matricula));
    }

    public List<MatriculaResponse> listar(Long cursoId, StatusMatricula status) {
        List<Matricula> lista;
        if (cursoId != null && status != null) {
            lista = repository.findByCurso_IdAndStatus(cursoId, status);
        } else if (cursoId != null) {
            lista = repository.findByCurso_Id(cursoId);
        } else if (status != null) {
            lista = repository.findByStatus(status);
        } else {
            lista = repository.findAll();
        }
        return lista.stream().map(this::converter).toList();
    }

    public MatriculaResponse buscar(Long id) {
        return converter(encontrar(id));
    }

    public MatriculaResponse atualizar(Long id, MatriculaRequest request) {
        Matricula matricula = encontrar(id);
        if (!List.of(StatusMatricula.ATIVA).contains(matricula.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Status não permite atualização");
        }
        Curso curso = cursoService.encontrar(request.cursoId());
        validar(request, curso, id);
        preencher(matricula, request, curso);
        // Não alteramos ID nem status no PUT.
        return converter(repository.save(matricula));
    }

    public StatusResponse cancelar(Long id) {
        Matricula matricula = encontrar(id);
        if (!List.of(StatusMatricula.ATIVA).contains(matricula.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Transição de status inválida");
        }
        matricula.setStatus(StatusMatricula.CANCELADA);
        matricula = repository.save(matricula);
        return new StatusResponse(matricula.getId(), matricula.getStatus());
    }

    public StatusResponse concluir(Long id) {
        Matricula matricula = encontrar(id);
        if (!List.of(StatusMatricula.ATIVA).contains(matricula.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Transição de status inválida");
        }
        matricula.setStatus(StatusMatricula.CONCLUIDA);
        matricula = repository.save(matricula);
        return new StatusResponse(matricula.getId(), matricula.getStatus());
    }

    private Matricula encontrar(Long id) {
        return repository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Matricula inexistente"));
    }

    // Regras compartilhadas entre POST e PUT.
    private void validar(MatriculaRequest request, Curso curso, Long ignorarId) {
        if (!curso.getAtivo()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Curso inativo");
        }
        long ocupacao = repository.contarOcupacao(curso.getId(),
                List.of(StatusMatricula.ATIVA), ignorarId);
        if (ocupacao + 1 > curso.getVagas()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Disponibilidade insuficiente");
        }
    }

    private void preencher(Matricula matricula, MatriculaRequest request, Curso curso) {
        matricula.setAluno(request.aluno());
        matricula.setEmailAluno(request.emailAluno());
        matricula.setDataMatricula(request.dataMatricula());
        matricula.setCurso(curso);
    }

    private MatriculaResponse converter(Matricula matricula) {
        return new MatriculaResponse(matricula.getId(), matricula.getAluno(), matricula.getEmailAluno(), matricula.getDataMatricula(),
                matricula.getStatus(), cursoService.converter(matricula.getCurso()));
    }
}
