package tarefas.com.api.dto;

import java.time.LocalDate;

public record DadosCadastroTarefa(
        String nome,
        LocalDate dataEntrega,
        String responsavel
) {
}
