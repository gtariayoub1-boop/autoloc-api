package tn.esprit.autoloc.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.autolocapi.domain.Client;

import java.util.List;

public interface IClientRepository extends JpaRepository<Client, Long> {

    // ======================= Atelier JPQL =======================

    // 4. Nombre de réservations effectuées par chaque client
    //    LEFT JOIN : les clients sans réservation apparaissent avec 0
    //    Chaque ligne : [idClient, nom, prenom, nombreReservations]
    @Query("SELECT c.idClient, c.nom, c.prenom, COUNT(r) FROM Client c LEFT JOIN c.reservations r " +
           "GROUP BY c.idClient, c.nom, c.prenom")
    List<Object[]> countReservationsByClient();
}
