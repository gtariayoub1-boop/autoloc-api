package tn.esprit.autoloc.autolocapi.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.autolocapi.domain.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationRepository extends JpaRepository<Reservation, Long> {

    // Réservations d'un client (via la relation Reservation.client)
    List<Reservation> findByClientIdClient(Long idClient);

    // 14. Réservations dont la date de début est postérieure à une date
    List<Reservation> findByDateDebutAfter(LocalDate date);

    // 15. Réservations dont la date de fin est antérieure à une date
    List<Reservation> findByDateFinBefore(LocalDate date);

    // ======================= Atelier JPQL =======================

    // 2. Réservations effectuées par un client (navigation r.client)
    @Query("SELECT r FROM Reservation r WHERE r.client.idClient = :idClient")
    List<Reservation> getReservationsByClient(@Param("idClient") Long idClient);
}
