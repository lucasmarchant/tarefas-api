package tarefas.com.api.Repository;



import org.springframework.data.jpa.repository.JpaRepository;
import tarefas.com.api.Model.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
}


