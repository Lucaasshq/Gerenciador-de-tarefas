package com.lucas.h.Gerenciador_tarefas.domain.entity;
import com.lucas.h.Gerenciador_tarefas.domain.enums.Prioridade;
import com.lucas.h.Gerenciador_tarefas.domain.enums.Status;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.util.Objects;

@Entity
@Table(name = "tarefa")
public class Tarefa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "titulo", length = 100, nullable = false)
    private String titulo;

    @Column(name = "descricao", length = 254, nullable = false)
    private String descricao;

    @NotNull(message = "O responsavel é obriátorio!")
    @ManyToOne
    @JoinColumn(name = "responsavel_id")
    private Responsavel responsavel;

    @NotNull(message = "A prioridade é obrigátoria!")
    @Enumerated(EnumType.STRING)
    private Prioridade prioridade;

    @NotNull(message = "O status é obrigátorio!")
    @Enumerated(EnumType.STRING)
    private Status status;

    @Override
    public String toString() {
        return "Tarefa{" +
                "titulo='" + titulo + '\'' +
                ", descricao='" + descricao + '\'' +
                ", responsavel=" + responsavel +
                ", prioridade=" + prioridade +
                ", status=" + status +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Tarefa tarefa = (Tarefa) o;
        return Objects.equals(id, tarefa.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Responsavel getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(Responsavel responsavel) {
        this.responsavel = responsavel;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(Prioridade prioridade) {
        this.prioridade = prioridade;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}
