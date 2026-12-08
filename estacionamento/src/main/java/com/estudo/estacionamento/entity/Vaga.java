package com.estudo.estacionamento.entity;

import jakarta.persistence.*;
import java.time.*;


@Entity
@Table(name = "vagas")
public class Vaga {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "numero", nullable = false)
    private String numero;

    @Column(name = "setor", nullable = false)
    private String setor;

    @Column(name = "ativo", nullable = false)
    private Boolean ativo;

    public Vaga() {}

    public Long getId() { return id; }

    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }

    public String getSetor() { return setor; }
    public void setSetor(String setor) { this.setor = setor; }

    public Boolean getAtivo() { return ativo; }
    public void setAtivo(Boolean ativo) { this.ativo = ativo; }
}
