package com.estudo.biblioteca.entity;

import jakarta.persistence.*;
import java.time.*;


@Entity
@Table(name = "emprestimos")
public class Emprestimo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "leitor", nullable = false)
    private String leitor;

    @Column(name = "email_leitor", nullable = false)
    private String emailLeitor;

    @Column(name = "data_emprestimo", nullable = false)
    private LocalDate dataEmprestimo;

    @Column(name = "data_prevista_devolucao", nullable = false)
    private LocalDate dataPrevistaDevolucao;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private StatusEmprestimo status;

    @ManyToOne(optional = false)
    @JoinColumn(name = "livro_id", nullable = false)
    private Livro livro;

    public Emprestimo() {}

    public Long getId() { return id; }

    public String getLeitor() { return leitor; }
    public void setLeitor(String leitor) { this.leitor = leitor; }

    public String getEmailLeitor() { return emailLeitor; }
    public void setEmailLeitor(String emailLeitor) { this.emailLeitor = emailLeitor; }

    public LocalDate getDataEmprestimo() { return dataEmprestimo; }
    public void setDataEmprestimo(LocalDate dataEmprestimo) { this.dataEmprestimo = dataEmprestimo; }

    public LocalDate getDataPrevistaDevolucao() { return dataPrevistaDevolucao; }
    public void setDataPrevistaDevolucao(LocalDate dataPrevistaDevolucao) { this.dataPrevistaDevolucao = dataPrevistaDevolucao; }

    public StatusEmprestimo getStatus() { return status; }
    public void setStatus(StatusEmprestimo status) { this.status = status; }

    public Livro getLivro() { return livro; }
    public void setLivro(Livro livro) { this.livro = livro; }
}
