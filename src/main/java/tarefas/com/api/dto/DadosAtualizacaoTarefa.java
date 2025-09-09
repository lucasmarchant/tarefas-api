package tarefas.com.api.dto;

import java.time.LocalDate;

public record DadosAtualizacaoTarefa(String nome, LocalDate dataEntrega, String responsavel) {
}
