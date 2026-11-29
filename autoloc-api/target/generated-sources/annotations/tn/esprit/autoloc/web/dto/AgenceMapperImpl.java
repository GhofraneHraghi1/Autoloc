package tn.esprit.autoloc.web.dto;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Agence;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-11-29T12:03:45+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.1 (Oracle Corporation)"
)
@Component
public class AgenceMapperImpl implements AgenceMapper {

    @Override
    public AgenceDTO toDto(Agence agence) {
        if ( agence == null ) {
            return null;
        }

        AgenceDTO agenceDTO = new AgenceDTO();

        agenceDTO.setNom( agence.getNom() );
        agenceDTO.setVille( agence.getVille() );
        agenceDTO.setAdresse( agence.getAdresse() );
        agenceDTO.setTelephone( agence.getTelephone() );

        return agenceDTO;
    }

    @Override
    public Agence fromDto(AgenceDTO agenceDTO) {
        if ( agenceDTO == null ) {
            return null;
        }

        Agence agence = new Agence();

        agence.setNom( agenceDTO.getNom() );
        agence.setVille( agenceDTO.getVille() );
        agence.setAdresse( agenceDTO.getAdresse() );
        agence.setTelephone( agenceDTO.getTelephone() );

        return agence;
    }

    @Override
    public List<AgenceDTO> toDtoList(List<Agence> agences) {
        if ( agences == null ) {
            return null;
        }

        List<AgenceDTO> list = new ArrayList<AgenceDTO>( agences.size() );
        for ( Agence agence : agences ) {
            list.add( toDto( agence ) );
        }

        return list;
    }

    @Override
    public List<Agence> fromDtoList(List<AgenceDTO> agenceDTOs) {
        if ( agenceDTOs == null ) {
            return null;
        }

        List<Agence> list = new ArrayList<Agence>( agenceDTOs.size() );
        for ( AgenceDTO agenceDTO : agenceDTOs ) {
            list.add( fromDto( agenceDTO ) );
        }

        return list;
    }
}
