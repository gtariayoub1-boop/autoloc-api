package tn.esprit.autoloc.autolocapi.web.controller;

import java.util.Map;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.domain.Client;
import tn.esprit.autoloc.autolocapi.dto.ClientRequestDto;
import tn.esprit.autoloc.autolocapi.dto.ClientResponseDto;
import tn.esprit.autoloc.autolocapi.service.IClientService;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class ClientController {

    private final IClientService clientService;

    // ======================= API DTO =======================

    // POST http://localhost:8081/api/clients
    @PostMapping("/api/clients")
    @ResponseStatus(HttpStatus.CREATED)
    public ClientResponseDto addClientDto(@Valid @RequestBody ClientRequestDto dto) {
        return clientService.addClient(dto);
    }

    // GET http://localhost:8081/api/clients/1
    @GetMapping("/api/clients/{id}")
    public ClientResponseDto getClientDto(@PathVariable("id") Long id) {
        return clientService.retrieveClientDto(id);
    }

    // =============== Anciens endpoints (entités) ===============

    // GET http://localhost:8081/client/retrieve-all-clients
    @GetMapping("/client/retrieve-all-clients")
    public List<Client> getClients() {
        return clientService.retrieveAllClients();
    }

    // GET http://localhost:8081/client/retrieve-client/1
    @GetMapping("/client/retrieve-client/{client-id}")
    public Client retrieveClient(@PathVariable("client-id") Long clientId) {
        return clientService.retrieveClient(clientId);
    }

    // POST http://localhost:8081/client/add-client
    @PostMapping("/client/add-client")
    public Client addClient(@RequestBody Client client) {
        return clientService.addClient(client);
    }

    // PUT http://localhost:8081/client/modify-client
    @PutMapping("/client/modify-client")
    public Client modifyClient(@RequestBody Client client) {
        return clientService.updateClient(client);
    }

    // DELETE http://localhost:8081/client/remove-client/1
    @DeleteMapping("/client/remove-client/{client-id}")
    public void removeClient(@PathVariable("client-id") Long clientId) {
        clientService.deleteClient(clientId);
    }

    // ======================= Atelier JPQL =======================

    // 4. GET /client/count-reservations
    @GetMapping("/client/count-reservations")
    public List<Map<String, Object>> countReservationsByClient() {
        return clientService.countReservationsByClient();
    }
}
