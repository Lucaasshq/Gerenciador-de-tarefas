package com.lucas.h.Gerenciador_tarefas.repository;

import com.lucas.h.Gerenciador_tarefas.domain.entity.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
}
