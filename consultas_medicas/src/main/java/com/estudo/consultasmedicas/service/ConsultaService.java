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
public class ConsultaService {
    private final ConsultaRepository repository;
    private final MedicoService medicoService;

    public ConsultaService(ConsultaRepository repository, MedicoService medicoService) {
        this.repository = repository;
        this.medicoService = medicoService;
    }

    public ConsultaResponse cadastrar(ConsultaRequest request) {
        Medico medico = medicoService.encontrar(request.medicoId());
        validar(request, medico, 0L); // ID zero: não há registro a ignorar
        Consulta consulta = new Consulta();
        preencher(consulta, request, medico);
        consulta.setStatus(StatusConsulta.AGENDADA);
        return converter(repository.save(consulta));
    }

    public List<ConsultaResponse> listar(Long medicoId, StatusConsulta status) {
        List<Consulta> lista;
        if (medicoId != null && status != null) {
            lista = repository.findByMedico_IdAndStatus(medicoId, status);
        } else if (medicoId != null) {
            lista = repository.findByMedico_Id(medicoId);
        } else if (status != null) {
            lista = repository.findByStatus(status);
        } else {
            lista = repository.findAll();
        }
        return lista.stream().map(this::converter).toList();
    }

    public ConsultaResponse buscar(Long id) {
        return converter(encontrar(id));
    }

    public ConsultaResponse atualizar(Long id, ConsultaRequest request) {
        Consulta consulta = encontrar(id);
        if (!List.of(StatusConsulta.AGENDADA).contains(consulta.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Status não permite atualização");
        }
        Medico medico = medicoService.encontrar(request.medicoId());
        validar(request, medico, id);
        preencher(consulta, request, medico);
        // Não alteramos ID nem status no PUT.
        return converter(repository.save(consulta));
    }

    public StatusResponse cancelar(Long id) {
        Consulta consulta = encontrar(id);
        if (!List.of(StatusConsulta.AGENDADA).contains(consulta.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Transição de status inválida");
        }
        consulta.setStatus(StatusConsulta.CANCELADA);
        consulta = repository.save(consulta);
        return new StatusResponse(consulta.getId(), consulta.getStatus());
    }

    public StatusResponse realizar(Long id) {
        Consulta consulta = encontrar(id);
        if (!List.of(StatusConsulta.AGENDADA).contains(consulta.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Transição de status inválida");
        }
        consulta.setStatus(StatusConsulta.REALIZADA);
        consulta = repository.save(consulta);
        return new StatusResponse(consulta.getId(), consulta.getStatus());
    }

    private Consulta encontrar(Long id) {
        return repository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Consulta inexistente"));
    }

    // Regras compartilhadas entre POST e PUT.
    private void validar(ConsultaRequest request, Medico medico, Long ignorarId) {
        if (!medico.getAtivo()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Medico inativo");
        }
        if (!request.dataHoraInicio().isBefore(request.dataHoraFim())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Período inválido");
        }
        if (repository.contarConflitos(medico.getId(), StatusConsulta.AGENDADA,
                request.dataHoraInicio(), request.dataHoraFim(), ignorarId) > 0) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Conflito de períodos");
        }
    }

    private void preencher(Consulta consulta, ConsultaRequest request, Medico medico) {
        consulta.setPaciente(request.paciente());
        consulta.setEmailPaciente(request.emailPaciente());
        consulta.setDataHoraInicio(request.dataHoraInicio());
        consulta.setDataHoraFim(request.dataHoraFim());
        consulta.setMotivo(request.motivo());
        consulta.setMedico(medico);
    }

    private ConsultaResponse converter(Consulta consulta) {
        return new ConsultaResponse(consulta.getId(), consulta.getPaciente(), consulta.getEmailPaciente(), consulta.getDataHoraInicio(), consulta.getDataHoraFim(), consulta.getMotivo(),
                consulta.getStatus(), medicoService.converter(consulta.getMedico()));
    }
}
