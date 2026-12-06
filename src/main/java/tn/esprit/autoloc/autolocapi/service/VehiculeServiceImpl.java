package tn.esprit.autoloc.autolocapi.service;
import tn.esprit.autoloc.autolocapi.domain.CategorieVehicule;
import tn.esprit.autoloc.autolocapi.domain.StatutVehicule;
import java.math.BigDecimal;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.domain.Equipement;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.repository.IAgenceRepository;
import tn.esprit.autoloc.autolocapi.repository.IEquipementRepository;
import tn.esprit.autoloc.autolocapi.repository.IVehiculeRepository;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VehiculeServiceImpl implements IVehiculeService {

    private final IVehiculeRepository vehiculeRepository;
    private final IAgenceRepository agenceRepository;
    private final IEquipementRepository equipementRepository;
    private final VehiculeValidator vehiculeValidator;
    private final JournalisationService journalisationService;

    @Override
    public Vehicule addVehicule(Vehicule vehicule) {
        // SRP : la validation et la journalisation sont déléguées à des classes dédiées
        vehiculeValidator.valider(vehicule);
        journalisationService.journaliser("Ajout du véhicule " + vehicule.getImmatriculation());
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule updateVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule retrieveVehicule(Long idVehicule) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule).orElse(null);
        if (vehicule == null) {
            throw new RuntimeException("Vehicule introuvable avec l'id : " + idVehicule);
        }
        return vehicule;
    }

    @Override
    public List<Vehicule> retrieveAllVehicules() {
        return vehiculeRepository.findAll();
    }

    @Override
    public void deleteVehicule(Long idVehicule) {
        vehiculeRepository.deleteById(idVehicule);
    }

    @Override
    @Transactional
    public Vehicule affecterVehicule(Long idVehicule, Long idAgence) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule).orElse(null);
        if (vehicule == null) {
            throw new RuntimeException("Vehicule introuvable avec l'id : " + idVehicule);
        }
        Agence agence = agenceRepository.findById(idAgence).orElse(null);
        if (agence == null) {
            throw new RuntimeException("Agence introuvable avec l'id : " + idAgence);
        }
        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule).orElse(null);
        if (vehicule == null) {
            throw new RuntimeException("Vehicule introuvable avec l'id : " + idVehicule);
        }
        Equipement equipement = equipementRepository.findById(idEquipement).orElse(null);
        if (equipement == null) {
            throw new RuntimeException("Equipement introuvable avec l'id : " + idEquipement);
        }
        vehicule.getEquipements().add(equipement);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule).orElse(null);
        if (vehicule == null) {
            throw new RuntimeException("Vehicule introuvable avec l'id : " + idVehicule);
        }
        Equipement equipement = equipementRepository.findById(idEquipement).orElse(null);
        if (equipement == null) {
            throw new RuntimeException("Equipement introuvable avec l'id : " + idEquipement);
        }
        vehicule.getEquipements().remove(equipement);
        return vehiculeRepository.save(vehicule);
    }

    // ======================= Atelier Keywords =======================

    @Override
    public List<Vehicule> findByMarque(String marque) {
        return vehiculeRepository.findByMarque(marque);
    }

    @Override
    public List<Vehicule> findByCategorie(CategorieVehicule categorie) {
        return vehiculeRepository.findByCategorie(categorie);
    }

    @Override
    public List<Vehicule> findByStatut(StatutVehicule statut) {
        return vehiculeRepository.findByStatut(statut);
    }

    @Override
    public List<Vehicule> findByMarqueContenant(String chaine) {
        return vehiculeRepository.findByMarqueContainingIgnoreCase(chaine);
    }

    @Override
    public List<Vehicule> findByModeleCommencantPar(String prefixe) {
        return vehiculeRepository.findByModeleStartingWithIgnoreCase(prefixe);
    }

    @Override
    public List<Vehicule> findByTarifSuperieurA(BigDecimal montant) {
        return vehiculeRepository.findByTarifJournalierGreaterThan(montant);
    }

    @Override
    public List<Vehicule> findByTarifInferieurA(BigDecimal montant) {
        return vehiculeRepository.findByTarifJournalierLessThan(montant);
    }

    @Override
    public List<Vehicule> findByTarifSuperieurOuEgalA(BigDecimal montant) {
        return vehiculeRepository.findByTarifJournalierGreaterThanEqual(montant);
    }

    @Override
    public List<Vehicule> findByMarqueEtStatut(String marque, StatutVehicule statut) {
        return vehiculeRepository.findByMarqueAndStatut(marque, statut);
    }

    @Override
    public List<Vehicule> findByCategorieOuCategorie(CategorieVehicule c1, CategorieVehicule c2) {
        return vehiculeRepository.findByCategorieOrCategorie(c1, c2);
    }

    @Override
    public List<Vehicule> findByMarqueEtTarifInferieurA(String marque, BigDecimal montant) {
        return vehiculeRepository.findByMarqueAndTarifJournalierLessThan(marque, montant);
    }

    @Override
    public List<Vehicule> findByStatutTriesParTarifCroissant(StatutVehicule statut) {
        return vehiculeRepository.findByStatutOrderByTarifJournalierAsc(statut);
    }

    @Override
    public List<Vehicule> findAllTriesParTarifDecroissant() {
        return vehiculeRepository.findAllByOrderByTarifJournalierDesc();
    }

    // ======================= Atelier JPQL =======================

    @Override
    public List<Vehicule> getVehiculesByAgence(Long idAgence) {
        return vehiculeRepository.getVehiculesByAgence(idAgence);
    }
}
