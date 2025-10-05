package com.nerds.todolist.model;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

//  ANOTATIONS DO LOMBOCK
@Getter
@Setter
@ToString

// ANOTATIONS DO SPRING
@Entity
@Table(name = "tarefas")
public class TarefaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "descricao")
    private String descricao;

    @Column(name = "data")
    @JsonFormat(pattern = "dd/MM/yyyy")
    private Date data;

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private EstadoTarefaEnum status;

}
