package com.estudo.biblioteca.service;

import com.estudo.biblioteca.entity.*;
import com.estudo.biblioteca.dto.*;
import com.estudo.biblioteca.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
@Transactional
public class EmprestimoService {
    private final EmprestimoRepository repository;
    private final LivroService livroService;

    public EmprestimoService(EmprestimoRepository repository, LivroService livroService) {
        this.repository = repository;
        this.livroService = livroService;
    }

    public EmprestimoResponse cadastrar(EmprestimoRequest request) {
        Livro livro = livroService.encontrar(request.livroId());
        validar(request, livro, 0L); // ID zero: não há registro a ignorar
        Emprestimo emprestimo = new Emprestimo();
        preencher(emprestimo, request, livro);
        emprestimo.setStatus(StatusEmprestimo.EMPRESTADO);
        return converter(repository.save(emprestimo));
    }

    public List<EmprestimoResponse> listar(Long livroId, StatusEmprestimo status) {
        List<Emprestimo> lista;
        if (livroId != null && status != null) {
            lista = repository.findByLivro_IdAndStatus(livroId, status);
        } else if (livroId != null) {
            lista = repository.findByLivro_Id(livroId);
        } else if (status != null) {
            lista = repository.findByStatus(status);
        } else {
            lista = repository.findAll();
        }
        return lista.stream().map(this::converter).toList();
    }

    public EmprestimoResponse buscar(Long id) {
        return converter(encontrar(id));
    }

    public EmprestimoResponse atualizar(Long id, EmprestimoRequest request) {
        Emprestimo emprestimo = encontrar(id);
        if (!List.of(StatusEmprestimo.EMPRESTADO).contains(emprestimo.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Status não permite atualização");
        }
        Livro livro = livroService.encontrar(request.livroId());
        validar(request, livro, id);
        preencher(emprestimo, request, livro);
        // Não alteramos ID nem status no PUT.
        return converter(repository.save(emprestimo));
    }

    public StatusResponse devolver(Long id) {
        Emprestimo emprestimo = encontrar(id);
        if (!List.of(StatusEmprestimo.EMPRESTADO).contains(emprestimo.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Transição de status inválida");
        }
        emprestimo.setStatus(StatusEmprestimo.DEVOLVIDO);
        emprestimo = repository.save(emprestimo);
        return new StatusResponse(emprestimo.getId(), emprestimo.getStatus());
    }

    public StatusResponse cancelar(Long id) {
        Emprestimo emprestimo = encontrar(id);
        if (!List.of(StatusEmprestimo.EMPRESTADO).contains(emprestimo.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Transição de status inválida");
        }
        emprestimo.setStatus(StatusEmprestimo.CANCELADO);
        emprestimo = repository.save(emprestimo);
        return new StatusResponse(emprestimo.getId(), emprestimo.getStatus());
    }

    private Emprestimo encontrar(Long id) {
        return repository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Emprestimo inexistente"));
    }

    // Regras compartilhadas entre POST e PUT.
    private void validar(EmprestimoRequest request, Livro livro, Long ignorarId) {
        if (!livro.getAtivo()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Livro inativo");
        }
        if (!request.dataEmprestimo().isBefore(request.dataPrevistaDevolucao())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Período inválido");
        }
        long ocupacao = repository.contarOcupacao(livro.getId(),
                List.of(StatusEmprestimo.EMPRESTADO), ignorarId);
        if (ocupacao + 1 > livro.getExemplares()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Disponibilidade insuficiente");
        }
    }

    private void preencher(Emprestimo emprestimo, EmprestimoRequest request, Livro livro) {
        emprestimo.setLeitor(request.leitor());
        emprestimo.setEmailLeitor(request.emailLeitor());
        emprestimo.setDataEmprestimo(request.dataEmprestimo());
        emprestimo.setDataPrevistaDevolucao(request.dataPrevistaDevolucao());
        emprestimo.setLivro(livro);
    }

    private EmprestimoResponse converter(Emprestimo emprestimo) {
        return new EmprestimoResponse(emprestimo.getId(), emprestimo.getLeitor(), emprestimo.getEmailLeitor(), emprestimo.getDataEmprestimo(), emprestimo.getDataPrevistaDevolucao(),
                emprestimo.getStatus(), livroService.converter(emprestimo.getLivro()));
    }
}
