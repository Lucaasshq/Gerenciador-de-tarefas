package com.lucas.h.Gerenciador_tarefas.domain.enums;

public enum Prioridade {

    BAIXA("Baixa"),
    MEDIA("Media"),
    ALTA("Alta");

    private String descricao;

    Prioridade(String d){
        this.descricao = d;
    }

    public String getDescricao(){
        return descricao;
    }
}
