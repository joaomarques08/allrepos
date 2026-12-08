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
public class LivroService {
    private final LivroRepository repository;

    public LivroService(LivroRepository repository) {
        this.repository = repository;
    }

    public LivroResponse cadastrar(LivroRequest request) {
        Livro livro = new Livro();
        livro.setTitulo(request.titulo());
        livro.setAutor(request.autor());
        livro.setExemplares(request.exemplares());
        livro.setAtivo(request.ativo());
        return converter(repository.save(livro));
    }

    public List<LivroResponse> listar() {
        return repository.findAll().stream().map(this::converter).toList();
    }

    public LivroResponse buscar(Long id) {
        return converter(encontrar(id));
    }

    public Livro encontrar(Long id) {
        return repository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Livro inexistente"));
    }

    public LivroResponse converter(Livro livro) {
        return new LivroResponse(livro.getId(), livro.getTitulo(), livro.getAutor(), livro.getExemplares(), livro.getAtivo());
    }
}
