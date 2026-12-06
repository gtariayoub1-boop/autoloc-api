package tn.esprit.autoloc.autolocapi.service;

import java.util.LinkedHashMap;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.repository.IAgenceRepository;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AgenceServiceImpl implements IAgenceService {

    private final IAgenceRepository agenceRepository;

    @Override
    public Agence addAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public Agence updateAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public Agence retrieveAgence(Long idAgence) {
        Agence agence = agenceRepository.findById(idAgence).orElse(null);
        if (agence == null) {
            throw new RuntimeException("Agence introuvable avec l'id : " + idAgence);
        }
        return agence;
    }

    @Override
    public List<Agence> retrieveAllAgences() {
        return agenceRepository.findAll();
    }

    @Override
    public void deleteAgence(Long idAgence) {
        agenceRepository.deleteById(idAgence);
    }

    // ======================= Atelier Keywords =======================

    @Override
    public List<Agence> findByVille(String ville) {
        return agenceRepository.findByVille(ville);
    }

    @Override
    public List<Agence> findByNomSeTerminantPar(String suffixe) {
        return agenceRepository.findByNomEndingWithIgnoreCase(suffixe);
    }

    // ======================= Atelier JPQL =======================

    // Transforme chaque Object[] [idAgence, nom, count] en objet JSON lisible
    @Override
    public List<Map<String, Object>> countVehiculesByAgence() {
        return agenceRepository.countVehiculesByAgence().stream()
                .map(row -> {
                    Map<String, Object> m = new LinkedHashMap<>();
                    m.put("idAgence", row[0]);
                    m.put("nomAgence", row[1]);
                    m.put("nombreVehicules", row[2]);
                    return m;
                })
                .toList();
    }
}
