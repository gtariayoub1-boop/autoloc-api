package tn.esprit.autoloc.autolocapi.service;

import java.time.LocalDate;
import tn.esprit.autoloc.autolocapi.domain.Reservation;
import tn.esprit.autoloc.autolocapi.dto.ReservationResponseDto;
import java.util.List;

public interface IReservationService {
    Reservation addReservation(Reservation reservation);
    Reservation updateReservation(Reservation reservation);
    Reservation retrieveReservation(Long idReservation);
    List<Reservation> retrieveAllReservations();
    void deleteReservation(Long idReservation);

    // Version DTO
    List<ReservationResponseDto> retrieveAllReservationsDto();
    List<ReservationResponseDto> retrieveReservationsByClient(Long idClient);

    // ---------- Atelier Keywords (réponses en DTO) ----------
    List<ReservationResponseDto> findByDateDebutApres(LocalDate date); // 14
    List<ReservationResponseDto> findByDateFinAvant(LocalDate date);   // 15

    // ---------- Atelier JPQL ----------
    List<ReservationResponseDto> getReservationsByClient(Long idClient);
}
