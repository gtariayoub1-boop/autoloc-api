package tn.esprit.autoloc.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.autolocapi.domain.Agence;

import java.util.List;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {

    // 4. Agences situées dans une ville donnée
    List<Agence> findByVille(String ville);

    // 7. Agences dont le nom se termine par une chaîne
    List<Agence> findByNomEndingWithIgnoreCase(String suffixe);
}
