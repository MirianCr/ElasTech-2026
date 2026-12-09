package org.example.atividadeSpring2.repository;


import org.example.AtividadeRest.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
}
