package com.estudo.matriculas.controller;

import com.estudo.matriculas.dto.*;
import com.estudo.matriculas.service.*;
import com.estudo.matriculas.entity.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/matriculas")
public class MatriculaController {
    private final MatriculaService service;
    public MatriculaController(MatriculaService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MatriculaResponse cadastrar(@Valid @RequestBody MatriculaRequest request) {
        return service.cadastrar(request);
    }
    @GetMapping
    public List<MatriculaResponse> listar(
            @RequestParam(required = false) Long cursoId,
            @RequestParam(required = false) StatusMatricula status) {
        return service.listar(cursoId, status);
    }
    @GetMapping("/{id}")
    public MatriculaResponse buscar(@PathVariable Long id) { return service.buscar(id); }

    @PutMapping("/{id}")
    public MatriculaResponse atualizar(@PathVariable Long id, @Valid @RequestBody MatriculaRequest request) {
        return service.atualizar(id, request);
    }

    @PatchMapping("/{id}/cancelamento")
    public StatusResponse cancelar(@PathVariable Long id) { return service.cancelar(id); }

    @PatchMapping("/{id}/conclusao")
    public StatusResponse concluir(@PathVariable Long id) { return service.concluir(id); }
}
