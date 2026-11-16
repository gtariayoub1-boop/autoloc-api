package tn.esprit.autoloc.autolocapi.service;

import org.springframework.stereotype.Component;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import java.math.BigDecimal;

/**
 * SRP : cette classe a une seule responsabilité, vérifier les règles
 * de validation métier d'un véhicule. Elle ne change que si ces règles changent.
 */
@Component
public class VehiculeValidator {

    public void valider(Vehicule vehicule) {
        if (vehicule == null) {
            throw new IllegalArgumentException("Le véhicule est obligatoire");
        }
        BigDecimal tarif = vehicule.getTarifJournalier();
        if (tarif == null || tarif.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Le tarif doit être positif");
        }
    }
}
