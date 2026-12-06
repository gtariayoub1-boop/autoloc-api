package tn.esprit.autoloc.autolocapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Données reçues lors de la création d'un client (POST /api/clients).
 * Nom et prénom obligatoires ; email et téléphone facultatifs.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientRequestDto {

    @NotBlank(message = "Le nom est obligatoire")
    @Size(max = 50)
    private String nom;

    @NotBlank(message = "Le prénom est obligatoire")
    @Size(max = 50)
    private String prenom;

    @Email(message = "Email invalide")
    @Size(max = 100)
    private String email;

    @Size(max = 20)
    private String telephone;
}
