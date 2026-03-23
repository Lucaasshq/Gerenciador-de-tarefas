package com.lucas.h.Gerenciador_tarefas.domain.enums;

public enum Status {
    EM_ANDAMENTO("Em Andamento"),
    CONCLUIDA("Concluida"),
    CANCELADA("Cancelada");

    private String descricao;

    Status(String d){
        this.descricao = d;
    }

    public String getDescricao() {
        return descricao;
    }
}
