package tn.esprit.autoloc.web.dto;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Contrat;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-11-29T12:03:45+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.1 (Oracle Corporation)"
)
@Component
public class ContratMapperImpl implements ContratMapper {

    @Override
    public ContratDTO toDto(Contrat contrat) {
        if ( contrat == null ) {
            return null;
        }

        ContratDTO contratDTO = new ContratDTO();

        contratDTO.setDateSignature( contrat.getDateSignature() );
        contratDTO.setMontantTotal( contrat.getMontantTotal() );
        contratDTO.setValide( contrat.getValide() );

        return contratDTO;
    }

    @Override
    public Contrat fromDto(ContratDTO contratDTO) {
        if ( contratDTO == null ) {
            return null;
        }

        Contrat contrat = new Contrat();

        contrat.setDateSignature( contratDTO.getDateSignature() );
        contrat.setMontantTotal( contratDTO.getMontantTotal() );
        contrat.setValide( contratDTO.getValide() );

        return contrat;
    }

    @Override
    public List<ContratDTO> toDtoList(List<Contrat> contrats) {
        if ( contrats == null ) {
            return null;
        }

        List<ContratDTO> list = new ArrayList<ContratDTO>( contrats.size() );
        for ( Contrat contrat : contrats ) {
            list.add( toDto( contrat ) );
        }

        return list;
    }

    @Override
    public List<Contrat> fromDtoList(List<ContratDTO> contratDTOs) {
        if ( contratDTOs == null ) {
            return null;
        }

        List<Contrat> list = new ArrayList<Contrat>( contratDTOs.size() );
        for ( ContratDTO contratDTO : contratDTOs ) {
            list.add( fromDto( contratDTO ) );
        }

        return list;
    }
}
