package tn.esprit.autoloc.web.dto;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Maintenance;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-11-29T12:03:45+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.1 (Oracle Corporation)"
)
@Component
public class MaintenanceMapperImpl implements MaintenanceMapper {

    @Override
    public MaintenanceDTO toDto(Maintenance maintenance) {
        if ( maintenance == null ) {
            return null;
        }

        MaintenanceDTO maintenanceDTO = new MaintenanceDTO();

        maintenanceDTO.setDateDebut( maintenance.getDateDebut() );
        maintenanceDTO.setDateFin( maintenance.getDateFin() );
        maintenanceDTO.setDescription( maintenance.getDescription() );

        return maintenanceDTO;
    }

    @Override
    public Maintenance fromDto(MaintenanceDTO maintenanceDTO) {
        if ( maintenanceDTO == null ) {
            return null;
        }

        Maintenance maintenance = new Maintenance();

        maintenance.setDateDebut( maintenanceDTO.getDateDebut() );
        maintenance.setDateFin( maintenanceDTO.getDateFin() );
        maintenance.setDescription( maintenanceDTO.getDescription() );

        return maintenance;
    }

    @Override
    public List<MaintenanceDTO> toDtoList(List<Maintenance> maintenances) {
        if ( maintenances == null ) {
            return null;
        }

        List<MaintenanceDTO> list = new ArrayList<MaintenanceDTO>( maintenances.size() );
        for ( Maintenance maintenance : maintenances ) {
            list.add( toDto( maintenance ) );
        }

        return list;
    }

    @Override
    public List<Maintenance> fromDtoList(List<MaintenanceDTO> maintenanceDTOs) {
        if ( maintenanceDTOs == null ) {
            return null;
        }

        List<Maintenance> list = new ArrayList<Maintenance>( maintenanceDTOs.size() );
        for ( MaintenanceDTO maintenanceDTO : maintenanceDTOs ) {
            list.add( fromDto( maintenanceDTO ) );
        }

        return list;
    }
}
