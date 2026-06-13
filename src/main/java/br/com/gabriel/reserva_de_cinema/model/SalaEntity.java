package br.com.gabriel.reserva_de_cinema.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "Salas")
@Data
public class SalaEntity {

    @GeneratedValue(strategy = GenerationType.UUID)
    @Id
    private UUID id;

    private Integer numero;

    private Integer LinhasCadeiras;
    private Integer ColunasCadeiras;

    @ManyToOne
    @JoinColumn(name = "cinema_id")
    private CinemaEntity cinema;

    @OneToMany(mappedBy = "sala", cascade = CascadeType.ALL)
    private List<CadeirasEntity> cadeiras = new ArrayList<>();

    @OneToMany(mappedBy = "sala")
    private List<SessoesEntity> sessoes;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updateAt;
}
