package tn.esprit.autoloc.autolocapi.web.controller;

import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.domain.Reservation;
import tn.esprit.autoloc.autolocapi.dto.ReservationResponseDto;
import tn.esprit.autoloc.autolocapi.service.IReservationService;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class ReservationController {

    private final IReservationService reservationService;

    // ======================= API DTO =======================

    // GET http://localhost:8081/api/reservations
    @GetMapping("/api/reservations")
    public List<ReservationResponseDto> getReservationsDto() {
        return reservationService.retrieveAllReservationsDto();
    }

    // GET http://localhost:8081/api/reservations/client/1
    @GetMapping("/api/reservations/client/{idClient}")
    public List<ReservationResponseDto> getReservationsByClient(@PathVariable("idClient") Long idClient) {
        return reservationService.retrieveReservationsByClient(idClient);
    }

    // =============== Anciens endpoints (entités) ===============

    @GetMapping("/reservation/retrieve-all-reservations")
    public List<Reservation> getReservations() {
        return reservationService.retrieveAllReservations();
    }

    @GetMapping("/reservation/retrieve-reservation/{reservation-id}")
    public Reservation retrieveReservation(@PathVariable("reservation-id") Long reservationId) {
        return reservationService.retrieveReservation(reservationId);
    }

    @PostMapping("/reservation/add-reservation")
    public Reservation addReservation(@RequestBody Reservation reservation) {
        return reservationService.addReservation(reservation);
    }

    @PutMapping("/reservation/modify-reservation")
    public Reservation modifyReservation(@RequestBody Reservation reservation) {
        return reservationService.updateReservation(reservation);
    }

    @DeleteMapping("/reservation/remove-reservation/{reservation-id}")
    public void removeReservation(@PathVariable("reservation-id") Long reservationId) {
        reservationService.deleteReservation(reservationId);
    }

    // ======================= Atelier Keywords =======================

    // 14. GET /api/reservations/debut-apres?date=2026-12-01
    @GetMapping("/api/reservations/debut-apres")
    public List<ReservationResponseDto> debutApres(
            @RequestParam("date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.findByDateDebutApres(date);
    }

    // 15. GET /api/reservations/fin-avant?date=2026-12-31
    @GetMapping("/api/reservations/fin-avant")
    public List<ReservationResponseDto> finAvant(
            @RequestParam("date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.findByDateFinAvant(date);
    }

    // ======================= Atelier JPQL =======================

    // 2. GET /reservation/client/4
    @GetMapping("/reservation/client/{idClient}")
    public List<ReservationResponseDto> getReservationsByClientJpql(@PathVariable("idClient") Long idClient) {
        return reservationService.getReservationsByClient(idClient);
    }
}
