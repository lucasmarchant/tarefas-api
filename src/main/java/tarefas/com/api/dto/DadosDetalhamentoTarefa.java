package tarefas.com.api.dto;

import tarefas.com.api.Model.Tarefa;

import java.time.LocalDate;

public record DadosDetalhamentoTarefa(String nome, LocalDate dataEntrega, String responsavel) {

    public DadosDetalhamentoTarefa(Tarefa tarefa) {
        this(tarefa.getNome(),tarefa.getDataEntrega(),tarefa.getResponsavel());
    }


}
