package tn.esprit.autoloc.autolocapi.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.autolocapi.domain.Agence;

import java.util.List;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {

    // 4. Agences situées dans une ville donnée
    List<Agence> findByVille(String ville);

    // 7. Agences dont le nom se termine par une chaîne
    List<Agence> findByNomEndingWithIgnoreCase(String suffixe);

    // ======================= Atelier JPQL =======================

    // 3. Nombre de véhicules de chaque agence
    //    LEFT JOIN : les agences sans véhicule apparaissent avec 0
    //    Chaque ligne : [idAgence, nom, nombreVehicules]
    @Query("SELECT a.idAgence, a.nom, COUNT(v) FROM Agence a LEFT JOIN a.vehicules v " +
           "GROUP BY a.idAgence, a.nom")
    List<Object[]> countVehiculesByAgence();
}
