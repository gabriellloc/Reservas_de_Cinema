package br.com.gabriel.reserva_de_cinema.services;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import br.com.gabriel.reserva_de_cinema.DTOs.CinemaDTO;
import br.com.gabriel.reserva_de_cinema.mapper.CinemaMapper;
import br.com.gabriel.reserva_de_cinema.model.CinemaEntity;
import br.com.gabriel.reserva_de_cinema.repository.CinemaRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CinemaServices {

    private final CinemaRepository cinemaRepository;
    private final CinemaMapper cinemaMapper;

    public CinemaDTO createACinema(CinemaDTO cinemaDTO) {
        var entity = this.cinemaMapper.toEntity(cinemaDTO);
        this.cinemaRepository.findByNome(entity.getNome()).ifPresent(cinema -> new RuntimeException(""));
        return this.cinemaMapper.toDTO(this.cinemaRepository.save(entity));
    }

    public CinemaDTO getCinema(UUID id) {
        return this.cinemaMapper.toDTO(this.cinemaRepository.findById(id).orElseThrow(() -> new RuntimeException("")));
    }

    public List<CinemaDTO> getCinemas() {
        return this.cinemaMapper.toDTOs(this.cinemaRepository.findAll());
    }

    public void deleteCinema(UUID id) {
        this.cinemaRepository.deleteById(id);
    }

    public CinemaDTO updateCinema(UUID id, CinemaDTO dto) {

        var cinema = this.cinemaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cinema não encontrado"));

        cinema.setNome(dto.nome());
        cinema.setEndereco(dto.endereco());
        cinema.setAbertura(dto.abertura());
        cinema.setFechamento(dto.fechamento());

        CinemaEntity cinemaAtualizado = cinemaRepository.save(cinema);

        return cinemaMapper.toDTO(cinemaAtualizado);
    }
}
