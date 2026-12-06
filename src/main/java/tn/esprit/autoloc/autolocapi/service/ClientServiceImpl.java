package tn.esprit.autoloc.autolocapi.service;
import java.util.LinkedHashMap;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.autolocapi.domain.Client;
import tn.esprit.autoloc.autolocapi.dto.ClientRequestDto;
import tn.esprit.autoloc.autolocapi.dto.ClientResponseDto;
import tn.esprit.autoloc.autolocapi.mapper.ClientMapper;
import tn.esprit.autoloc.autolocapi.repository.IClientRepository;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements IClientService {

    private final IClientRepository clientRepository;
    private final ClientMapper clientMapper;

    @Override
    public Client addClient(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public Client updateClient(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public Client retrieveClient(Long idClient) {
        Client client = clientRepository.findById(idClient).orElse(null);
        if (client == null) {
            throw new RuntimeException("Client introuvable avec l'id : " + idClient);
        }
        return client;
    }

    @Override
    public List<Client> retrieveAllClients() {
        return clientRepository.findAll();
    }

    @Override
    public void deleteClient(Long idClient) {
        clientRepository.deleteById(idClient);
    }

    // ---------- DTO ----------

    @Override
    public ClientResponseDto addClient(ClientRequestDto dto) {
        Client client = clientMapper.toEntity(dto);
        Client saved = clientRepository.save(client);
        return clientMapper.toResponseDto(saved);
    }

    @Override
    public ClientResponseDto retrieveClientDto(Long idClient) {
        return clientMapper.toResponseDto(retrieveClient(idClient));
    }

    // ======================= Atelier JPQL =======================

    // Transforme chaque Object[] [idClient, nom, prenom, count] en objet JSON lisible
    @Override
    public List<Map<String, Object>> countReservationsByClient() {
        return clientRepository.countReservationsByClient().stream()
                .map(row -> {
                    Map<String, Object> m = new LinkedHashMap<>();
                    m.put("idClient", row[0]);
                    m.put("nom", row[1]);
                    m.put("prenom", row[2]);
                    m.put("nombreReservations", row[3]);
                    return m;
                })
                .toList();
    }
}
