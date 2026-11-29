package tn.esprit.autoloc.web.dto;

import org.mapstruct.Mapper;
import tn.esprit.autoloc.domain.Paiement;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PaiementMapper {
    PaiementDTO toDto(Paiement paiement);
    Paiement fromDto(PaiementDTO paiementDTO);
    List<PaiementDTO> toDtoList(List<Paiement> paiements);
    List<Paiement> fromDtoList(List<PaiementDTO> paiementDTOs);
}
