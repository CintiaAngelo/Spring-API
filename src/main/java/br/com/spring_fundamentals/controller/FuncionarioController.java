package br.com.spring_fundamentals.controller;

import br.com.spring_fundamentals.model.FuncionarioModel;
import br.com.spring_fundamentals.service.FuncionarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/funcionario")
public class FuncionarioController {

    @Autowired
    private FuncionarioService service;

    //http://localhost:8080/funcionario
    @GetMapping
    public Collection<FuncionarioModel> listFuncionario() {
        return service.getAllFuncionarios();
    }


    //http://localhost:8080/funcionario?nome=Thiago&idade=30
    @PostMapping
    public FuncionarioModel addFuncionario(
            @RequestParam String nome,
            @RequestParam Integer idade) {
        return service.addFuncionario(nome, idade);
    }

    //http://localhost:8080/funcionario/1?nome=Maria&idade=28
    @PutMapping("/{id}")
    public ResponseEntity<FuncionarioModel> updateFuncionario(
            @PathVariable Long id,
            @RequestParam String nome,
            @RequestParam Integer idade) {

        FuncionarioModel f = service.updateFuncionario(id, nome, idade);
        if (f == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(f);
    }

    //http://localhost:8080/funcionario/1?nome=Ana
    @PatchMapping("/{id}")
    public ResponseEntity<FuncionarioModel> patchFuncionario(
            @PathVariable Long id,
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) Integer idade) {

        FuncionarioModel funcionario = service.findById(id);
        if (funcionario == null) {
            return ResponseEntity.notFound().build();
        }

        if (nome != null) {
            funcionario.setNome(nome);
        }
        if (idade != null) {
            funcionario.setIdade(idade);
        }

        FuncionarioModel updated = service.save(funcionario);
        return ResponseEntity.ok(updated);
    }


    //http://localhost:8080/funcionario/1
    @DeleteMapping("/{id}")
    public String deleteFuncionario(@PathVariable Long id) {
        return service.deleteFuncionario(id);
    }
}
