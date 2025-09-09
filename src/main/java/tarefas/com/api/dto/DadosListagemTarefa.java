package tarefas.com.api.dto;

import tarefas.com.api.Model.Tarefa;

import java.time.LocalDate;

public record DadosListagemTarefa(Long id, String nome, LocalDate dataEntrega, String responsavel) {

    public DadosListagemTarefa(Tarefa tarefa) {
        this(tarefa.getId(),tarefa.getNome(),tarefa.getDataEntrega(),tarefa.getResponsavel());
    }

}
