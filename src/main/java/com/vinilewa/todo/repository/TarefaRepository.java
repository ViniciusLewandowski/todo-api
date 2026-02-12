package com.vinilewa.todo.repository;

import com.vinilewa.todo.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TarefaRepository extends JpaRepository<Tarefa,Long>{

}
