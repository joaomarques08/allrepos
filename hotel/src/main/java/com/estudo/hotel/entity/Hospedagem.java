package com.estudo.hotel.entity;

import jakarta.persistence.*;
import java.time.*;


@Entity
@Table(name = "hospedagens")
public class Hospedagem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "hospede", nullable = false)
    private String hospede;

    @Column(name = "email_hospede", nullable = false)
    private String emailHospede;

    @Column(name = "quantidade_hospedes", nullable = false)
    private Integer quantidadeHospedes;

    @Column(name = "data_entrada", nullable = false)
    private LocalDate dataEntrada;

    @Column(name = "data_saida", nullable = false)
    private LocalDate dataSaida;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private StatusHospedagem status;

    @ManyToOne(optional = false)
    @JoinColumn(name = "quarto_id", nullable = false)
    private Quarto quarto;

    public Hospedagem() {}

    public Long getId() { return id; }

    public String getHospede() { return hospede; }
    public void setHospede(String hospede) { this.hospede = hospede; }

    public String getEmailHospede() { return emailHospede; }
    public void setEmailHospede(String emailHospede) { this.emailHospede = emailHospede; }

    public Integer getQuantidadeHospedes() { return quantidadeHospedes; }
    public void setQuantidadeHospedes(Integer quantidadeHospedes) { this.quantidadeHospedes = quantidadeHospedes; }

    public LocalDate getDataEntrada() { return dataEntrada; }
    public void setDataEntrada(LocalDate dataEntrada) { this.dataEntrada = dataEntrada; }

    public LocalDate getDataSaida() { return dataSaida; }
    public void setDataSaida(LocalDate dataSaida) { this.dataSaida = dataSaida; }

    public StatusHospedagem getStatus() { return status; }
    public void setStatus(StatusHospedagem status) { this.status = status; }

    public Quarto getQuarto() { return quarto; }
    public void setQuarto(Quarto quarto) { this.quarto = quarto; }
}
