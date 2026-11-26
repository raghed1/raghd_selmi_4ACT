package tn.esprit.raghd_selmi_4act.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.raghd_selmi_4act.entities.Agence;

public interface AgenceRepository extends JpaRepository<Agence, Long> {

    // 4. Agences situees dans une ville donnee
    List<Agence> findByVille(String ville);

    // 7. Agences dont le nom se termine par une chaine (LIKE %x)
    List<Agence> findByNomEndingWith(String suffixe);
}
