package tn.esprit.autoloc.autolocapi.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Données renvoyées par l'API pour un client.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientResponseDto {
    private Long idClient;
    private String nom;
    private String prenom;
    private String telephone;
}
