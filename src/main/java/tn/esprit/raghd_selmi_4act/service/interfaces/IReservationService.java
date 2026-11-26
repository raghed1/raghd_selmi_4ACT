package tn.esprit.raghd_selmi_4act.service.interfaces;

import java.time.LocalDate;
import tn.esprit.raghd_selmi_4act.entities.Reservation;

import java.util.List;

public interface IReservationService {

    List<Reservation> retrieveAllReservations();

    Reservation retrieveReservation(Long id);

    Reservation addReservation(Reservation entity);

    Reservation modifyReservation(Reservation entity);

    void removeReservation(Long id);

    // ===== Atelier Keywords =====
    List<Reservation> retrieveReservationsByDateDebutAfter(LocalDate date);

    List<Reservation> retrieveReservationsByDateFinBefore(LocalDate date);
}
