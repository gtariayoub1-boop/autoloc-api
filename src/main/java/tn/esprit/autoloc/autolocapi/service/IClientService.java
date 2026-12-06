package tn.esprit.autoloc.autolocapi.service;
import java.util.Map;
import tn.esprit.autoloc.autolocapi.domain.Client;
import tn.esprit.autoloc.autolocapi.dto.ClientRequestDto;
import tn.esprit.autoloc.autolocapi.dto.ClientResponseDto;
import java.util.List;

public interface IClientService {
    Client addClient(Client client);
    Client updateClient(Client client);
    Client retrieveClient(Long idClient);
    List<Client> retrieveAllClients();
    void deleteClient(Long idClient);

    // Version DTO
    ClientResponseDto addClient(ClientRequestDto dto);
    ClientResponseDto retrieveClientDto(Long idClient);

    // ---------- Atelier JPQL ----------
    List<Map<String, Object>> countReservationsByClient();
}
