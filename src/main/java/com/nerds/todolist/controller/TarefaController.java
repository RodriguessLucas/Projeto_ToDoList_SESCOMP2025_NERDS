package com.nerds.todolist.controller;
import com.nerds.todolist.model.TarefaEntity;
import com.nerds.todolist.service.TarefaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController()
@RequestMapping("/api")
public class TarefaController {

    @Autowired
    private TarefaService tarefaService;

    @GetMapping("/tarefas")
    public List<TarefaEntity> getTarefas(){
        return  tarefaService.findAllTarefas();
    }


    @GetMapping("/tarefa/{id}")
    public TarefaEntity getTarefa(@PathVariable Long id){
        return tarefaService.findById(id);
    }

    @PutMapping("/atualizar/{id}")
    public TarefaEntity updateTarefa(
            @PathVariable Long id,
            @RequestBody TarefaEntity tarefaEntity) {

        return tarefaService.update(id, tarefaEntity);

    }

    @PostMapping("/salvar")
    public TarefaEntity salvar(@RequestBody TarefaEntity tarefaEntity){
        return tarefaService.save(tarefaEntity);
    }

    @DeleteMapping("/deletar/{id}")
    public void deletar(@PathVariable Long id){
        tarefaService.deleteById(id);
    }

}
