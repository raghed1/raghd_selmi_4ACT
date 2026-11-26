package tn.esprit.raghd_selmi_4act.repository;

import java.util.List;
import java.time.LocalDate;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.raghd_selmi_4act.entities.Reservation;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    // 14. Reservations dont la date de debut est posterieure a une date
    List<Reservation> findByDateDebutAfter(LocalDate date);

    // 15. Reservations dont la date de fin est anterieure a une date
    List<Reservation> findByDateFinBefore(LocalDate date);
}
