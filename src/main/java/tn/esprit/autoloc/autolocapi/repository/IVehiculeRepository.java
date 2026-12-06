package tn.esprit.autoloc.autolocapi.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.autolocapi.domain.CategorieVehicule;
import tn.esprit.autoloc.autolocapi.domain.StatutVehicule;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

/**
 * Atelier Keywords : uniquement des méthodes dérivées Spring Data JPA
 * (aucune requête JPQL ni SQL native).
 */
public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    // ---------- Partie I : recherches simples ----------
    // 1. Véhicules d'une marque précise
    List<Vehicule> findByMarque(String marque);

    // 2. Véhicules d'une catégorie donnée
    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    // 3. Véhicules ayant un statut donné (ex : DISPONIBLE)
    List<Vehicule> findByStatut(StatutVehicule statut);

    // ---------- Partie II : recherches partielles ----------
    // 5. Marque contenant une chaîne (insensible à la casse)
    List<Vehicule> findByMarqueContainingIgnoreCase(String chaine);

    // 6. Modèle commençant par une chaîne
    List<Vehicule> findByModeleStartingWithIgnoreCase(String prefixe);

    // ---------- Partie III : comparaisons numériques ----------
    // 8. Tarif strictement supérieur à un montant (ex : 100 DT)
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal montant);

    // 9. Tarif strictement inférieur à un montant (ex : 50 DT)
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal montant);

    // 10. Tarif supérieur ou égal à un montant (ex : 80 DT)
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal montant);

    // ---------- Partie IV : combinaison de critères ----------
    // 11. Marque donnée ET statut donné (ex : DISPONIBLE)
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);

    // 12. Catégorie X OU catégorie Y (ex : SUV ou BERLINE)
    List<Vehicule> findByCategorieOrCategorie(CategorieVehicule categorie1, CategorieVehicule categorie2);

    // 13. Marque donnée ET tarif inférieur à un montant (ex : 100 DT)
    List<Vehicule> findByMarqueAndTarifJournalierLessThan(String marque, BigDecimal montant);

    // ---------- Partie VI : tri des résultats ----------
    // 17. Véhicules d'un statut donné triés par tarif croissant
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);

    // 18. Tous les véhicules triés par tarif décroissant
    List<Vehicule> findAllByOrderByTarifJournalierDesc();

    // ======================= Atelier JPQL =======================

    // 1. Véhicules appartenant à une agence donnée (navigation v.agence)
    @Query("SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence")
    List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);
}
