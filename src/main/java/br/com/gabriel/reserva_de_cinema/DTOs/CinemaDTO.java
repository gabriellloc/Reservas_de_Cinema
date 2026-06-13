package br.com.gabriel.reserva_de_cinema.DTOs;

import java.time.LocalTime;
import java.util.UUID;

public record CinemaDTO(
        UUID id,
        String nome,
        String endereco,
        LocalTime abertura,
        LocalTime fechamento) {
}
