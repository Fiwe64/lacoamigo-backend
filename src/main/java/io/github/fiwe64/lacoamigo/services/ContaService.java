package io.github.fiwe64.lacoamigo.services;

import io.github.fiwe64.lacoamigo.entities.Conta;
import io.github.fiwe64.lacoamigo.entities.exceptions.ContaNotFoundException;
import io.github.fiwe64.lacoamigo.repositories.ContaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ContaService {

    @Autowired
    private ContaRepository contaRepository;



    // buscar por ID
    public Conta findById(Long id){
        Optional<Conta> obj = contaRepository.findById(id);

        return obj.orElseThrow(() -> new ContaNotFoundException("Conta não encontrada"));
    }
}
