package tn.esprit.autoloc.web.dto;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Equipement;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-11-29T12:03:44+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.1 (Oracle Corporation)"
)
@Component
public class EquipementMapperImpl implements EquipementMapper {

    @Override
    public EquipementDTO toDto(Equipement equipement) {
        if ( equipement == null ) {
            return null;
        }

        EquipementDTO equipementDTO = new EquipementDTO();

        equipementDTO.setLibelle( equipement.getLibelle() );

        return equipementDTO;
    }

    @Override
    public Equipement fromDto(EquipementDTO equipementDTO) {
        if ( equipementDTO == null ) {
            return null;
        }

        Equipement equipement = new Equipement();

        equipement.setLibelle( equipementDTO.getLibelle() );

        return equipement;
    }

    @Override
    public List<EquipementDTO> toDtoList(List<Equipement> equipements) {
        if ( equipements == null ) {
            return null;
        }

        List<EquipementDTO> list = new ArrayList<EquipementDTO>( equipements.size() );
        for ( Equipement equipement : equipements ) {
            list.add( toDto( equipement ) );
        }

        return list;
    }

    @Override
    public List<Equipement> fromDtoList(List<EquipementDTO> equipementDTOs) {
        if ( equipementDTOs == null ) {
            return null;
        }

        List<Equipement> list = new ArrayList<Equipement>( equipementDTOs.size() );
        for ( EquipementDTO equipementDTO : equipementDTOs ) {
            list.add( fromDto( equipementDTO ) );
        }

        return list;
    }
}
