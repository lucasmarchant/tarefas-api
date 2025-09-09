package tarefas.com.api.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tarefas.com.api.Model.Tarefa;
import tarefas.com.api.Repository.TarefaRepository;
import tarefas.com.api.dto.DadosAtualizacaoTarefa;
import tarefas.com.api.dto.DadosCadastroTarefa;
import tarefas.com.api.dto.DadosDetalhamentoTarefa;
import tarefas.com.api.dto.DadosListagemTarefa;

import java.util.List;
import java.util.Optional;

import static java.util.stream.Collectors.toList;

@RestController
@RequestMapping("tarefas")
public class TarefaController {

    @Autowired
    private TarefaRepository repository;

    @PostMapping
    public void cadastrar(@RequestBody DadosCadastroTarefa dados){
        repository.save(new Tarefa(dados));
    }

    @GetMapping
    public List<DadosListagemTarefa> listar(){
        return repository.findAll().stream().map(DadosListagemTarefa::new).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DadosDetalhamentoTarefa> buscarPorId(@PathVariable Long id){
        Optional<Tarefa> tarefaOptional = repository.findById(id);

        if (tarefaOptional.isPresent()) {
            return ResponseEntity.ok(new DadosDetalhamentoTarefa(tarefaOptional.get()));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id){
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<DadosDetalhamentoTarefa> atualizar(@PathVariable Long id, @RequestBody DadosAtualizacaoTarefa dados){
        Optional<Tarefa> tarefaOptional = repository.findById(id);

        if (tarefaOptional.isPresent()) {
            Tarefa tarefa = tarefaOptional.get();
            tarefa.atualizarInformacoes(dados);
            repository.save(tarefa);
            return ResponseEntity.ok(new DadosDetalhamentoTarefa(tarefa));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

}
