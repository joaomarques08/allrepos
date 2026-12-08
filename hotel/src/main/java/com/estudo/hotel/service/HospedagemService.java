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
public class HospedagemService {
    private final HospedagemRepository repository;
    private final QuartoService quartoService;

    public HospedagemService(HospedagemRepository repository, QuartoService quartoService) {
        this.repository = repository;
        this.quartoService = quartoService;
    }

    public HospedagemResponse cadastrar(HospedagemRequest request) {
        Quarto quarto = quartoService.encontrar(request.quartoId());
        validar(request, quarto, 0L); // ID zero: não há registro a ignorar
        Hospedagem hospedagem = new Hospedagem();
        preencher(hospedagem, request, quarto);
        hospedagem.setStatus(StatusHospedagem.RESERVADA);
        return converter(repository.save(hospedagem));
    }

    public List<HospedagemResponse> listar(Long quartoId, StatusHospedagem status) {
        List<Hospedagem> lista;
        if (quartoId != null && status != null) {
            lista = repository.findByQuarto_IdAndStatus(quartoId, status);
        } else if (quartoId != null) {
            lista = repository.findByQuarto_Id(quartoId);
        } else if (status != null) {
            lista = repository.findByStatus(status);
        } else {
            lista = repository.findAll();
        }
        return lista.stream().map(this::converter).toList();
    }

    public HospedagemResponse buscar(Long id) {
        return converter(encontrar(id));
    }

    public HospedagemResponse atualizar(Long id, HospedagemRequest request) {
        Hospedagem hospedagem = encontrar(id);
        if (!List.of(StatusHospedagem.RESERVADA).contains(hospedagem.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Status não permite atualização");
        }
        Quarto quarto = quartoService.encontrar(request.quartoId());
        validar(request, quarto, id);
        preencher(hospedagem, request, quarto);
        // Não alteramos ID nem status no PUT.
        return converter(repository.save(hospedagem));
    }

    public StatusResponse cancelar(Long id) {
        Hospedagem hospedagem = encontrar(id);
        if (!List.of(StatusHospedagem.RESERVADA).contains(hospedagem.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Transição de status inválida");
        }
        hospedagem.setStatus(StatusHospedagem.CANCELADA);
        hospedagem = repository.save(hospedagem);
        return new StatusResponse(hospedagem.getId(), hospedagem.getStatus());
    }

    public StatusResponse concluir(Long id) {
        Hospedagem hospedagem = encontrar(id);
        if (!List.of(StatusHospedagem.RESERVADA).contains(hospedagem.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Transição de status inválida");
        }
        hospedagem.setStatus(StatusHospedagem.CONCLUIDA);
        hospedagem = repository.save(hospedagem);
        return new StatusResponse(hospedagem.getId(), hospedagem.getStatus());
    }

    private Hospedagem encontrar(Long id) {
        return repository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Hospedagem inexistente"));
    }

    // Regras compartilhadas entre POST e PUT.
    private void validar(HospedagemRequest request, Quarto quarto, Long ignorarId) {
        if (!quarto.getAtivo()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Quarto inativo");
        }
        if (!request.dataEntrada().isBefore(request.dataSaida())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Período inválido");
        }
        if (request.quantidadeHospedes() > quarto.getCapacidade()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Capacidade excedida");
        }
        if (repository.contarConflitos(quarto.getId(), StatusHospedagem.RESERVADA,
                request.dataEntrada(), request.dataSaida(), ignorarId) > 0) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Conflito de períodos");
        }
    }

    private void preencher(Hospedagem hospedagem, HospedagemRequest request, Quarto quarto) {
        hospedagem.setHospede(request.hospede());
        hospedagem.setEmailHospede(request.emailHospede());
        hospedagem.setQuantidadeHospedes(request.quantidadeHospedes());
        hospedagem.setDataEntrada(request.dataEntrada());
        hospedagem.setDataSaida(request.dataSaida());
        hospedagem.setQuarto(quarto);
    }

    private HospedagemResponse converter(Hospedagem hospedagem) {
        return new HospedagemResponse(hospedagem.getId(), hospedagem.getHospede(), hospedagem.getEmailHospede(), hospedagem.getQuantidadeHospedes(), hospedagem.getDataEntrada(), hospedagem.getDataSaida(),
                hospedagem.getStatus(), quartoService.converter(hospedagem.getQuarto()));
    }
}
