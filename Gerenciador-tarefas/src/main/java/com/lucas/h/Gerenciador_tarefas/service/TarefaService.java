package com.lucas.h.Gerenciador_tarefas.service;

import com.lucas.h.Gerenciador_tarefas.domain.dto.TarefaRequestDTO;
import com.lucas.h.Gerenciador_tarefas.domain.entity.Responsavel;
import com.lucas.h.Gerenciador_tarefas.domain.entity.Tarefa;
import com.lucas.h.Gerenciador_tarefas.domain.enums.Status;
import com.lucas.h.Gerenciador_tarefas.repository.TarefaRepository;
import jakarta.transaction.TransactionScoped;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TarefaService {

    private TarefaRepository tarefaRepository;

    private ResponsavelService responsavelService;

    TarefaService(TarefaRepository t, ResponsavelService r){
        this. tarefaRepository = t;
        this.responsavelService = r;
    }

    @Transactional
    public Tarefa create(Tarefa tarefa){
        tarefa.setStatus(Status.EM_ANDAMENTO);
        return tarefaRepository.save(tarefa);
    }

    public List<Tarefa> findAllTask(){
        return tarefaRepository.findAll();
    }

    public Tarefa findById(Long id){
        return tarefaRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Tarefa de id: "+id+" não encontrada")
        );
    }

    @Transactional
    public void deleteById(Long id){
        Tarefa t = findById(id);
        tarefaRepository.deleteById(t.getId());
    }

    @Transactional
    public Tarefa update(TarefaRequestDTO tarefaRequestDTO){
        Tarefa tEcontrada = findById(tarefaRequestDTO.id());
        Responsavel responsavel = responsavelService.buscarPorId(tarefaRequestDTO.responsavelId());

        Tarefa tarefa = tarefaRequestDTO.toEntity(tEcontrada.getResponsavel());
        tarefa.setResponsavel(responsavel);
        return tarefaRepository.save(tarefa);

    }
}
