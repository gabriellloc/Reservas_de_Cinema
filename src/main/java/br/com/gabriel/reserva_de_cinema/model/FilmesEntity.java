package br.com.gabriel.reserva_de_cinema.model;

import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "Filmes")
public class FilmesEntity {

    @GeneratedValue(strategy = GenerationType.UUID)
    @Id
    private UUID id;

    private String titulo;
    private LocalTime duracao;
    private Integer classificacaoIndicativa;
    private String tema;

    @OneToMany(mappedBy = "filme")
    private List<SessoesEntity> sessoes;
}
