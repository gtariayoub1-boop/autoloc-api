package tn.esprit.autoloc.autolocapi.service;

import java.util.Map;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import java.util.List;

public interface IAgenceService {
    Agence addAgence(Agence agence);
    Agence updateAgence(Agence agence);
    Agence retrieveAgence(Long idAgence);
    List<Agence> retrieveAllAgences();
    void deleteAgence(Long idAgence);

    // ---------- Atelier Keywords ----------
    List<Agence> findByVille(String ville);              // 4
    List<Agence> findByNomSeTerminantPar(String suffixe); // 7

    // ---------- Atelier JPQL ----------
    List<Map<String, Object>> countVehiculesByAgence();
}
