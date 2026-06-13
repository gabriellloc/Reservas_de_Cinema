package br.com.gabriel.reserva_de_cinema.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "Sessoes")
public class SessoesEntity {

    @GeneratedValue(strategy = GenerationType.UUID)
    @Id
    private UUID id;

    private LocalDateTime inicio;
    // Vai ser definido automaticamente com o tempo do filme.
    private LocalDateTime fim;
    private BigDecimal preco;

    @ManyToOne
    @JoinColumn(name = "filme_id")
    private FilmesEntity filme;

    @ManyToOne
    @JoinColumn(name = "sala_id")
    private SalaEntity sala;
}
