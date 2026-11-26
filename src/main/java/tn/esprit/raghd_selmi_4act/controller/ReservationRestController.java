package tn.esprit.raghd_selmi_4act.controller;

import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.raghd_selmi_4act.entities.Reservation;
import tn.esprit.raghd_selmi_4act.service.interfaces.IReservationService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/reservation")
public class ReservationRestController {

    private final IReservationService reservationService;

    // http://localhost:8090/autoloc/reservation/retrieve-all-reservations
    @GetMapping("/retrieve-all-reservations")
    public List<Reservation> getReservations() {
        List<Reservation> listReservations = reservationService.retrieveAllReservations();
        return listReservations;
    }

    // http://localhost:8090/autoloc/reservation/retrieve-reservation/1
    @GetMapping("/retrieve-reservation/{reservation-id}")
    public Reservation retrieveReservation(@PathVariable("reservation-id") Long reservationId) {
        Reservation reservation = reservationService.retrieveReservation(reservationId);
        return reservation;
    }

    // http://localhost:8090/autoloc/reservation/add-reservation
    @PostMapping("/add-reservation")
    public Reservation addReservation(@RequestBody Reservation c) {
        Reservation reservation = reservationService.addReservation(c);
        return reservation;
    }

    // http://localhost:8090/autoloc/reservation/remove-reservation/1
    @DeleteMapping("/remove-reservation/{reservation-id}")
    public void removeReservation(@PathVariable("reservation-id") Long reservationId) {
        reservationService.removeReservation(reservationId);
    }

    // http://localhost:8090/autoloc/reservation/modify-reservation
    @PutMapping("/modify-reservation")
    public Reservation modifyReservation(@RequestBody Reservation c) {
        Reservation reservation = reservationService.modifyReservation(c);
        return reservation;
    }

    // ===== Atelier Keywords =====

    // 14. http://localhost:8090/autoloc/reservation/retrieve-by-date-debut-after?date=2026-06-01
    @GetMapping("/retrieve-by-date-debut-after")
    public List<Reservation> getReservationsByDateDebutAfter(
            @RequestParam("date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.retrieveReservationsByDateDebutAfter(date);
    }

    // 15. http://localhost:8090/autoloc/reservation/retrieve-by-date-fin-before?date=2026-06-01
    @GetMapping("/retrieve-by-date-fin-before")
    public List<Reservation> getReservationsByDateFinBefore(
            @RequestParam("date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.retrieveReservationsByDateFinBefore(date);
    }
}
