package com.lucas.h.Gerenciador_tarefas;

import com.lucas.h.Gerenciador_tarefas.domain.dto.TarefaRequestDTO;
import com.lucas.h.Gerenciador_tarefas.domain.entity.Tarefa;
import com.lucas.h.Gerenciador_tarefas.service.ResponsavelService;
import com.lucas.h.Gerenciador_tarefas.service.TarefaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    private TarefaService tarefaService;

    TarefaController(TarefaService tarefaService){
        this.tarefaService = tarefaService;
    }

    @GetMapping()
    public ResponseEntity<List<Tarefa>>listarTarefas(){
        List<Tarefa> tarefaList = tarefaService.findAllTask();
        return ResponseEntity.status(HttpStatus.OK).body(tarefaList);
    }

    @PostMapping()
    public ResponseEntity<Void>criarTarefa(@RequestBody Tarefa tarefa){
        Tarefa t = tarefaService.create(tarefa);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tarefa>buscarPorId(@PathVariable Long id){
        Tarefa tEncontrada = tarefaService.findById(id);
        return ResponseEntity.status(HttpStatus.OK).body(tEncontrada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>excluir(@PathVariable Long id){
        tarefaService.deleteById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PutMapping()
    public ResponseEntity<Tarefa>editar(@RequestBody TarefaRequestDTO tarefaRequestDTO){
        Tarefa tarefaAtualizada = tarefaService.update(tarefaRequestDTO);
        return ResponseEntity.status(HttpStatus.OK).body(tarefaAtualizada);
    }
}
