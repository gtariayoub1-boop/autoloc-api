package tn.esprit.autoloc.autolocapi.service;

import java.time.LocalDate;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.autolocapi.domain.Reservation;
import tn.esprit.autoloc.autolocapi.dto.ReservationResponseDto;
import tn.esprit.autoloc.autolocapi.mapper.ReservationMapper;
import tn.esprit.autoloc.autolocapi.repository.IReservationRepository;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements IReservationService {

    private final IReservationRepository reservationRepository;
    private final ReservationMapper reservationMapper;

    @Override
    public Reservation addReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation updateReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation retrieveReservation(Long idReservation) {
        Reservation reservation = reservationRepository.findById(idReservation).orElse(null);
        if (reservation == null) {
            throw new RuntimeException("Reservation introuvable avec l'id : " + idReservation);
        }
        return reservation;
    }

    @Override
    public List<Reservation> retrieveAllReservations() {
        return reservationRepository.findAll();
    }

    @Override
    public void deleteReservation(Long idReservation) {
        reservationRepository.deleteById(idReservation);
    }

    // ---------- DTO ----------

    @Override
    public List<ReservationResponseDto> retrieveAllReservationsDto() {
        return reservationMapper.toResponseDtoList(reservationRepository.findAll());
    }

    @Override
    public List<ReservationResponseDto> retrieveReservationsByClient(Long idClient) {
        return reservationMapper.toResponseDtoList(reservationRepository.findByClientIdClient(idClient));
    }

    // ======================= Atelier Keywords =======================

    @Override
    public List<ReservationResponseDto> findByDateDebutApres(LocalDate date) {
        return reservationMapper.toResponseDtoList(reservationRepository.findByDateDebutAfter(date));
    }

    @Override
    public List<ReservationResponseDto> findByDateFinAvant(LocalDate date) {
        return reservationMapper.toResponseDtoList(reservationRepository.findByDateFinBefore(date));
    }

    // ======================= Atelier JPQL =======================

    // Converti en DTO pour ne pas sérialiser Client/Vehicule (boucle JSON Client <-> Reservation)
    @Override
    public List<ReservationResponseDto> getReservationsByClient(Long idClient) {
        return reservationMapper.toResponseDtoList(reservationRepository.getReservationsByClient(idClient));
    }
}
