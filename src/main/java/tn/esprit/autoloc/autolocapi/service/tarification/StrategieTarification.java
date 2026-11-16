package tn.esprit.autoloc.autolocapi.service.tarification;

/**
 * Patron Strategy : abstraction commune à toutes les politiques tarifaires.
 */
public interface StrategieTarification {

    double calculer(double tarifJournalier, int jours);
}
