package br.com.spring_fundamentals.service;

import br.com.spring_fundamentals.model.FuncionarioModel;
import br.com.spring_fundamentals.repository.FuncionarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public class FuncionarioService {

    @Autowired
    private FuncionarioRepository repository;

    public Collection<FuncionarioModel> getAllFuncionarios() {
        return repository.findAll();
    }

    public FuncionarioModel addFuncionario(String nome, Integer idade) {
        FuncionarioModel f = new FuncionarioModel(null, nome, idade);
        return repository.salvar(f);
    }

    public FuncionarioModel updateFuncionario(Long id, String nome, Integer idade) {
        FuncionarioModel f = repository.findById(id);
        if (f == null) return null;
        f.setNome(nome);
        f.setIdade(idade);
        return repository.salvar(f);
    }

    public FuncionarioModel updateFuncionarioParcial(Long id, String nome, Integer idade) {
        FuncionarioModel f = repository.findById(id);
        if (f == null) {
            throw new RuntimeException("Funcionário não encontrado");
        }

        if (nome != null) {
            f.setNome(nome);
        }
        if (idade != null) {
            f.setIdade(idade);
        }

        return repository.salvar(f);
    }

    public FuncionarioModel findById(Long id) {
        return repository.findById(id);
    }

    public FuncionarioModel save(FuncionarioModel f) {
        return repository.salvar(f);
    }

    public String deleteFuncionario(Long id) {
        if (!repository.existsById(id)) {
            return "Funcionário não encontrado!";
        }
        repository.delete(id);
        return "Funcionário removido!";
    }
}
