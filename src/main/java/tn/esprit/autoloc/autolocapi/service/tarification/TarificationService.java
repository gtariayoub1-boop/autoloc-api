package tn.esprit.autoloc.autolocapi.service.tarification;

import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Set;

/**
 * Contexte du patron Strategy.
 * Spring injecte toutes les implémentations de StrategieTarification dans la Map :
 * la clé est le nom du bean ("standard", "weekend", "longueDuree", "entreprise").
 * OCP : ajouter une politique = créer une nouvelle classe @Component,
 * sans modifier ce service.
 */
@Service
public class TarificationService {

    private final Map<String, StrategieTarification> strategies;

    public TarificationService(Map<String, StrategieTarification> strategies) {
        this.strategies = strategies;
    }

    public double calculer(String typeTarif, double tarifJournalier, int jours) {
        if (jours <= 0) {
            throw new IllegalArgumentException("Le nombre de jours doit être positif");
        }
        StrategieTarification strategie = strategies.get(typeTarif);
        if (strategie == null) {
            throw new IllegalArgumentException("Type de tarif inconnu : " + typeTarif
                    + ". Types disponibles : " + strategies.keySet());
        }
        return strategie.calculer(tarifJournalier, jours);
    }

    public Set<String> typesDisponibles() {
        return strategies.keySet();
    }
}
