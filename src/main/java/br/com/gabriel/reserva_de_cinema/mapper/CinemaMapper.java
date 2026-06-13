package br.com.gabriel.reserva_de_cinema.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import br.com.gabriel.reserva_de_cinema.DTOs.CinemaDTO;
import br.com.gabriel.reserva_de_cinema.model.CinemaEntity;

@Mapper(componentModel = "spring")
public interface CinemaMapper {
    CinemaEntity toEntity(CinemaDTO dto);

    CinemaDTO toDTO(CinemaEntity entity);

    List<CinemaDTO> toDTOs(List<CinemaEntity> entity);
}
