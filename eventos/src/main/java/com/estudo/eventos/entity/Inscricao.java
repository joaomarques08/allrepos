package com.estudo.eventos.entity;

import jakarta.persistence.*;
import java.time.*;


@Entity
@Table(name = "inscricoes")
public class Inscricao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "participante", nullable = false)
    private String participante;

    @Column(name = "email_participante", nullable = false)
    private String emailParticipante;

    @Column(name = "quantidade", nullable = false)
    private Integer quantidade;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private StatusInscricao status;

    @ManyToOne(optional = false)
    @JoinColumn(name = "evento_id", nullable = false)
    private Evento evento;

    public Inscricao() {}

    public Long getId() { return id; }

    public String getParticipante() { return participante; }
    public void setParticipante(String participante) { this.participante = participante; }

    public String getEmailParticipante() { return emailParticipante; }
    public void setEmailParticipante(String emailParticipante) { this.emailParticipante = emailParticipante; }

    public Integer getQuantidade() { return quantidade; }
    public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }

    public StatusInscricao getStatus() { return status; }
    public void setStatus(StatusInscricao status) { this.status = status; }

    public Evento getEvento() { return evento; }
    public void setEvento(Evento evento) { this.evento = evento; }
}
