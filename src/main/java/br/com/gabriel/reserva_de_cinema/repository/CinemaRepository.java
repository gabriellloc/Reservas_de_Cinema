package br.com.gabriel.reserva_de_cinema.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.gabriel.reserva_de_cinema.model.CinemaEntity;
import java.util.Optional;

public interface CinemaRepository extends JpaRepository<CinemaEntity, UUID> {
    Optional<CinemaEntity> findByNome(String nome);
}
