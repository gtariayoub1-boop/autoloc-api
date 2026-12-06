package tn.esprit.autoloc.autolocapi.service;
import tn.esprit.autoloc.autolocapi.domain.CategorieVehicule;
import tn.esprit.autoloc.autolocapi.domain.StatutVehicule;
import java.math.BigDecimal;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import java.util.List;

public interface IVehiculeService {
    Vehicule addVehicule(Vehicule vehicule);
    Vehicule updateVehicule(Vehicule vehicule);
    Vehicule retrieveVehicule(Long idVehicule);
    List<Vehicule> retrieveAllVehicules();
    void deleteVehicule(Long idVehicule);
    Vehicule affecterVehicule(Long idVehicule, Long idAgence);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    // ---------- Atelier Keywords ----------
    List<Vehicule> findByMarque(String marque);                                  // 1
    List<Vehicule> findByCategorie(CategorieVehicule categorie);                 // 2
    List<Vehicule> findByStatut(StatutVehicule statut);                          // 3
    List<Vehicule> findByMarqueContenant(String chaine);                         // 5
    List<Vehicule> findByModeleCommencantPar(String prefixe);                    // 6
    List<Vehicule> findByTarifSuperieurA(BigDecimal montant);                    // 8
    List<Vehicule> findByTarifInferieurA(BigDecimal montant);                    // 9
    List<Vehicule> findByTarifSuperieurOuEgalA(BigDecimal montant);              // 10
    List<Vehicule> findByMarqueEtStatut(String marque, StatutVehicule statut);   // 11
    List<Vehicule> findByCategorieOuCategorie(CategorieVehicule c1, CategorieVehicule c2); // 12
    List<Vehicule> findByMarqueEtTarifInferieurA(String marque, BigDecimal montant);       // 13
    List<Vehicule> findByStatutTriesParTarifCroissant(StatutVehicule statut);    // 17
    List<Vehicule> findAllTriesParTarifDecroissant();                            // 18

    // ---------- Atelier JPQL ----------
    List<Vehicule> getVehiculesByAgence(Long idAgence);
}
