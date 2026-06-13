package br.com.gabriel.reserva_de_cinema.controllers;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.gabriel.reserva_de_cinema.DTOs.CinemaDTO;
import br.com.gabriel.reserva_de_cinema.services.CinemaServices;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("v1/cinema")
@RequiredArgsConstructor
public class CinemaController {

    private final CinemaServices cinemaServices;

    @PostMapping
    public ResponseEntity<CinemaDTO> criandoCinema(@RequestBody CinemaDTO cinemaDTO) {
        var result = this.cinemaServices.createACinema(cinemaDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    @GetMapping
    public ResponseEntity<List<CinemaDTO>> getCinema() {
        return ResponseEntity.ok(this.cinemaServices.getCinemas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CinemaDTO> getCinemas(@PathVariable UUID id) {
        return ResponseEntity.ok(this.cinemaServices.getCinema(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCinema(@PathVariable UUID id) {
        this.cinemaServices.deleteCinema(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<CinemaDTO> updateCinema(@PathVariable UUID id, @RequestBody CinemaDTO dto) {
        CinemaDTO cinemaAtualizado = this.cinemaServices.updateCinema(id, dto);

        return ResponseEntity.ok(cinemaAtualizado);
    }

}
