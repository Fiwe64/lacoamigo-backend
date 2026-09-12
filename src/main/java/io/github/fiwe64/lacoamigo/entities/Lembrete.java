package io.github.fiwe64.lacoamigo.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@Table(name = "tb_lembretes")
public class Lembrete {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String Titulo;
    private String descricao;

    // lembrete criado originalmente pela conta X
    @ManyToOne
    @JoinColumn(name = "criado_por_id")
    private Conta criadoPor;

    // Lembrete criado para Conta Y ou X
    @ManyToOne
    @JoinColumn(name = "criado_para_id")
    private Conta criadoPara;
}
