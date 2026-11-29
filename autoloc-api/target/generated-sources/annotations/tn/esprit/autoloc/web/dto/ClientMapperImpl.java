package tn.esprit.autoloc.web.dto;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Client;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-11-29T12:03:45+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.1 (Oracle Corporation)"
)
@Component
public class ClientMapperImpl implements ClientMapper {

    @Override
    public ClientDTO toDto(Client client) {
        if ( client == null ) {
            return null;
        }

        ClientDTO clientDTO = new ClientDTO();

        clientDTO.setNom( client.getNom() );
        clientDTO.setPrenom( client.getPrenom() );
        clientDTO.setEmail( client.getEmail() );
        clientDTO.setTelephone( client.getTelephone() );
        clientDTO.setNumPermis( client.getNumPermis() );
        clientDTO.setDateInscription( client.getDateInscription() );

        return clientDTO;
    }

    @Override
    public Client fromDto(ClientDTO clientDTO) {
        if ( clientDTO == null ) {
            return null;
        }

        Client client = new Client();

        client.setNom( clientDTO.getNom() );
        client.setPrenom( clientDTO.getPrenom() );
        client.setEmail( clientDTO.getEmail() );
        client.setTelephone( clientDTO.getTelephone() );
        client.setNumPermis( clientDTO.getNumPermis() );
        client.setDateInscription( clientDTO.getDateInscription() );

        return client;
    }

    @Override
    public List<ClientDTO> toDtoList(List<Client> clients) {
        if ( clients == null ) {
            return null;
        }

        List<ClientDTO> list = new ArrayList<ClientDTO>( clients.size() );
        for ( Client client : clients ) {
            list.add( toDto( client ) );
        }

        return list;
    }

    @Override
    public List<Client> fromDtoList(List<ClientDTO> clientDTOs) {
        if ( clientDTOs == null ) {
            return null;
        }

        List<Client> list = new ArrayList<Client>( clientDTOs.size() );
        for ( ClientDTO clientDTO : clientDTOs ) {
            list.add( fromDto( clientDTO ) );
        }

        return list;
    }
}
