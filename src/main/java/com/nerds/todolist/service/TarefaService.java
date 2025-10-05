package com.nerds.todolist.service;

import com.nerds.todolist.model.TarefaEntity;
import com.nerds.todolist.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TarefaService {

    @Autowired
    private TarefaRepository tarefaRepository;


    public List<TarefaEntity> findAllTarefas() {
        return tarefaRepository.findAll();
    }

    public TarefaEntity findById(Long id) {
        return tarefaRepository.findById(id).orElse(null);
    }

    public TarefaEntity save(TarefaEntity tarefaEntity) {
        return tarefaRepository.save(tarefaEntity);
    }

    public TarefaEntity update(Long id,TarefaEntity tarefaEntity) {
        Optional<TarefaEntity> auxTarefa = tarefaRepository.findById(id);

        if(auxTarefa.isEmpty()) {
            return null;
        }
        auxTarefa.get().setDescricao(tarefaEntity.getDescricao());
        auxTarefa.get().setData(tarefaEntity.getData());
        auxTarefa.get().setStatus(tarefaEntity.getStatus());
        return tarefaRepository.save(auxTarefa.get());
    }

    public void deleteById(Long id) {
        tarefaRepository.deleteById(id);
    }
}
