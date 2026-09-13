package io.github.fiwe64.lacoamigo.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Data
@Entity
@NoArgsConstructor
@Table(name = "tb_conta")
public class Conta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nomeUsuario;
    private String email;
    private String password;


    // outras contas associadas a conta
    @ManyToMany
    @JoinTable(
            name = "conta_amigos",
            joinColumns = @JoinColumn(name = "conta_id"),
            inverseJoinColumns = @JoinColumn(name = "amigo_id")
    )
    private Set<Conta> amigos = new HashSet<>();


    @OneToMany
    @JoinTable(
            name = "meus_lembretes",
            joinColumns = @JoinColumn(name = "conta_id"),
            inverseJoinColumns = @JoinColumn(name = "lemnbrete_id")
    )
    private Set<Lembrete> lembretes = new HashSet<>();

}
