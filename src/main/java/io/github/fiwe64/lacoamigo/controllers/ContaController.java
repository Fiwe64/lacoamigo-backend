package io.github.fiwe64.lacoamigo.controllers;


import io.github.fiwe64.lacoamigo.entities.Conta;
import io.github.fiwe64.lacoamigo.repositories.ContaRepository;
import io.github.fiwe64.lacoamigo.services.ContaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/contas")
public class ContaController {

    //Serviço de Contas
    ContaService contaService;


    // Procurar por ID
    @GetMapping(value = "/{id}")
    public ResponseEntity<Conta> findById(@PathVariable Long id){
        Conta obj = contaService.findById(id);
        return ResponseEntity.ok().body(obj);
    }
}
