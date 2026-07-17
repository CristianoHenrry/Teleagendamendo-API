package com.upe.teleagendamento.controller;

import com.upe.teleagendamento.model.Agendamento;
import com.upe.teleagendamento.repository.AgendamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Controlador REST para gerenciar agendamentos
@RestController
@RequestMapping("/agendamento")
public class AgendamentoController {
    @Autowired
    private AgendamentoRepository agendamentoRepository;


    @PostMapping
    public String cadastrar(@RequestBody Agendamento agendamento){
        agendamentoRepository.save(agendamento);
        return "Agendamento cadastrado com sucesso!";
    }
    @GetMapping
    public List<Agendamento> listar(){
        return agendamentoRepository.findAll();
    }

    @DeleteMapping("/{id}")
    public String deletar(@PathVariable Long id){
        agendamentoRepository.deleteById(id);
        return "Agendamento deletado com sucesso!";
    }
    @PutMapping("/{id}")
    public String atualizar(@PathVariable Long id, @RequestBody Agendamento agendamentoAtualizado){
       // Garante que o id do agendamento a ser atualizado seja o mesmo do id passado na URL
        agendamentoAtualizado.setId(id);

        // Salva o agendamento atualizado no banco de dados
        agendamentoRepository.save(agendamentoAtualizado);
        return "Agendamento atualizado com sucesso!";

    }

}

