package com.lucas.h.Gerenciador_tarefas.domain.dto;

import com.lucas.h.Gerenciador_tarefas.domain.entity.Responsavel;
import com.lucas.h.Gerenciador_tarefas.domain.entity.Tarefa;
import com.lucas.h.Gerenciador_tarefas.domain.enums.Prioridade;
import com.lucas.h.Gerenciador_tarefas.domain.enums.Status;

public record TarefaRequestDTO (

        Long id,
        String titulo,
        String descricao,
        Long responsavelId,
        Prioridade prioridade,
        Status status
){
    public Tarefa toEntity(Responsavel responsavel) {
        Tarefa tarefa = new Tarefa();

        tarefa.setId(this.id());
        tarefa.setTitulo(this.titulo());
        tarefa.setDescricao(this.descricao());
        tarefa.setPrioridade(this.prioridade());
        tarefa.setStatus(this.status());
        tarefa.setResponsavel(responsavel);
        return tarefa;
    }
}
