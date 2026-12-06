package tn.esprit.autoloc.autolocapi.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.autoloc.autolocapi.domain.StatutReservation;

import java.time.LocalDate;

/**
 * Vue "à plat" d'une réservation : infos essentielles du client et du véhicule,
 * sans exposer directement les entités Client et Vehicule.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservationResponseDto {
    private Long idReservation;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private StatutReservation statut;

    // Client
    private String nomClient;
    private String prenomClient;

    // Véhicule
    private String marqueVehicule;
    private String modeleVehicule;
    private String immatriculationVehicule;
}
