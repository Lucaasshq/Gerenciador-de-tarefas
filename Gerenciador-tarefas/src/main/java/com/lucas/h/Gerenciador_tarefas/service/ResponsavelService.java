package com.lucas.h.Gerenciador_tarefas.service;

import com.lucas.h.Gerenciador_tarefas.domain.entity.Responsavel;
import com.lucas.h.Gerenciador_tarefas.repository.ResponsavelRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResponsavelService {

    private ResponsavelRepository responsavelRepository;

    ResponsavelService(ResponsavelRepository responsavelRepository){
        this.responsavelRepository = responsavelRepository;
    }

    @Transactional
    public void criarResponsavel(Responsavel responsavel){
        responsavelRepository.save(responsavel);
    }

    public List<Responsavel> listarResponsaveis(){
        return responsavelRepository.findAll();
    }

    public Responsavel buscarPorId(Long id){
        return responsavelRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Responsavel de id: "+id+ " não foi encontrado")
        );
    }

    @Transactional
    public void deletarResponsavel(Long id){
        Responsavel rEnc = buscarPorId(id);
        responsavelRepository.deleteById(rEnc.getId());
    }
}
