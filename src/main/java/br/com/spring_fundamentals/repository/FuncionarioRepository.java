package br.com.spring_fundamentals.repository;

import br.com.spring_fundamentals.model.FuncionarioModel;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class FuncionarioRepository {

    private final Map<Long, FuncionarioModel> funcionarios = new HashMap<>();
    private Long counter = 1L;

    public Collection<FuncionarioModel> findAll() {
        return funcionarios.values();
    }

    public FuncionarioModel salvar(FuncionarioModel f) {
        if (f.getId() == null) {
            f.setId(counter++);
        }
        funcionarios.put(f.getId(), f);
        return f;
    }

    public FuncionarioModel findById(Long id) {
        return funcionarios.get(id);
    }

    public void delete(Long id) {
        funcionarios.remove(id);
    }

    public boolean existsById(Long id) {
        return funcionarios.containsKey(id);
    }
}
