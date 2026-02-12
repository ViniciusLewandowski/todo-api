package com.vinilewa.todo.service;

import com.vinilewa.todo.exception.TarefaNaoEncontradaException;
import com.vinilewa.todo.model.Tarefa;
import com.vinilewa.todo.repository.TarefaRepository;
import org.springframework.stereotype.Service;
import com.vinilewa.todo.dto.TarefaDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

@Service
public class TarefaService {

    private final TarefaRepository tarefaRepository;

    public TarefaService(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    }


    public Tarefa criarTarefa(Tarefa tarefa) {
        return tarefaRepository.save(tarefa);
    }


    public List<Tarefa> listarTodas() {
        return tarefaRepository.findAll();
    }

    public Tarefa buscarPorId(Long id) {
        return tarefaRepository.findById(id)
                .orElseThrow(() -> new TarefaNaoEncontradaException(id));
    }


    public Tarefa atualizar(Long id, Tarefa novaTarefa) {
        Tarefa tarefa = buscarPorId(id);

        tarefa.setTitulo(novaTarefa.getTitulo());
        tarefa.setDescricao(novaTarefa.getDescricao());
        tarefa.setConcluida(novaTarefa.isConcluida());

        return tarefaRepository.save(tarefa);
    }

    public void deletar(Long id) {
        if (!tarefaRepository.existsById(id)) {
            throw new TarefaNaoEncontradaException(id);
        }
        tarefaRepository.deleteById(id);
    }


    public Tarefa concluir(Long id) {
        Tarefa tarefa = buscarPorId(id);
        tarefa.setConcluida(true);
        return tarefaRepository.save(tarefa);
    }

    public Page<TarefaDTO> listarComPaginacao(Pageable pageable) {
        return tarefaRepository.findAll(pageable)
                .map(this::converterParaDTO);
    }

    public TarefaDTO salvar(TarefaDTO dto) {
        Tarefa tarefa = new Tarefa();
        tarefa.setTitulo(dto.getTitulo());
        tarefa.setDescricao(dto.getDescricao());
        tarefa.setConcluida(dto.isConcluida());

        Tarefa salva = tarefaRepository.save(tarefa);

        return converterParaDTO(salva);
    }

    private TarefaDTO converterParaDTO(Tarefa tarefa) {
        return new TarefaDTO(
                tarefa.getId(),
                tarefa.getTitulo(),
                tarefa.getDescricao(),
                tarefa.isConcluida()
        );
    }



}
