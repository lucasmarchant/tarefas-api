package tarefas.com.api.Model;

import jakarta.persistence.*;
import lombok.*;
import lombok.AccessLevel;
import tarefas.com.api.dto.DadosAtualizacaoTarefa;
import tarefas.com.api.dto.DadosCadastroTarefa;
import tarefas.com.api.dto.DadosListagemTarefa;

import java.time.LocalDate;


@Table(name = "tarefas")
@Entity(name = "tarefa")
@Getter
@NoArgsConstructor(access = AccessLevel.PUBLIC)
@EqualsAndHashCode(of = "id")
public class Tarefa {
    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public LocalDate getDataEntrega() {
        return dataEntrega;
    }

    public String getResponsavel() {
        return responsavel;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    private LocalDate dataEntrega;

    @Column(nullable = false)
    private String responsavel;

    public Tarefa(DadosCadastroTarefa dados) {
        this.nome = dados.nome();
        this.responsavel = dados.responsavel();
        this.dataEntrega = dados.dataEntrega();
    }

    // Construtor padrão manual
    public Tarefa() {
    }

    // Método para atualizar as informações
    public void atualizarInformacoes(DadosAtualizacaoTarefa dados) {
        if (dados.nome() != null) {
            this.nome = dados.nome();
        }
        if (dados.dataEntrega() != null) {
            this.dataEntrega = dados.dataEntrega();
        }
        if (dados.responsavel() != null) {
            this.responsavel = dados.responsavel();
        }
    }


}
