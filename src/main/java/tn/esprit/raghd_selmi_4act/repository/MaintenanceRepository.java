package tn.esprit.raghd_selmi_4act.repository;

import java.util.List;
import java.time.LocalDate;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.raghd_selmi_4act.entities.Maintenance;

public interface MaintenanceRepository extends JpaRepository<Maintenance, Long> {

    // 16. Maintenances dont la date de fin est comprise entre deux dates
    List<Maintenance> findByDateFinBetween(LocalDate debut, LocalDate fin);
}
