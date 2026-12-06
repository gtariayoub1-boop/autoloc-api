package tn.esprit.autoloc.autolocapi.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.autolocapi.domain.Client;
import tn.esprit.autoloc.autolocapi.dto.ClientRequestDto;
import tn.esprit.autoloc.autolocapi.dto.ClientResponseDto;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    // RequestDto -> Entité (les champs non fournis par le DTO sont ignorés)
    @Mapping(target = "idClient", ignore = true)
    @Mapping(target = "numPermis", ignore = true)
    @Mapping(target = "dateInscription", expression = "java(java.time.LocalDate.now())")
    @Mapping(target = "reservations", ignore = true)
    Client toEntity(ClientRequestDto dto);

    // Entité -> ResponseDto
    ClientResponseDto toResponseDto(Client client);
}
