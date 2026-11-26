package tn.esprit.raghd_selmi_4act.repository;

import tn.esprit.raghd_selmi_4act.entities.StatutVehicule;
import tn.esprit.raghd_selmi_4act.entities.CategorieVehicule;
import java.util.List;
import java.math.BigDecimal;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.raghd_selmi_4act.entities.Vehicule;

public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    // ===== Partie I : recherches simples =====
    // 1. Vehicules d'une marque precise
    List<Vehicule> findByMarque(String marque);

    // 2. Vehicules d'une categorie donnee
    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    // 3. Vehicules ayant un statut donne (ex : DISPONIBLE)
    List<Vehicule> findByStatut(StatutVehicule statut);

    // ===== Partie II : recherches partielles =====
    // 5. Marque contenant une chaine (LIKE %x%)
    List<Vehicule> findByMarqueContaining(String chaine);

    // 6. Modele commencant par une chaine (LIKE x%)
    List<Vehicule> findByModeleStartingWith(String prefixe);

    // ===== Partie III : comparaisons numeriques =====
    // 8. Tarif > valeur
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    // 9. Tarif < valeur
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);

    // 10. Tarif >= valeur
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);

    // ===== Partie IV : combinaison de criteres =====
    // 11. Marque ET statut
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);

    // 12. Categorie 1 OU categorie 2 (ex : SUV ou BERLINE)
    List<Vehicule> findByCategorieOrCategorie(CategorieVehicule categorie1, CategorieVehicule categorie2);

    // 13. Marque ET tarif < valeur
    List<Vehicule> findByMarqueAndTarifJournalierLessThan(String marque, BigDecimal tarif);

    // ===== Partie VI : tri des resultats =====
    // 17. Vehicules d'un statut donne, tarif croissant
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);

    // 18. Tous les vehicules, tarif decroissant
    List<Vehicule> findAllByOrderByTarifJournalierDesc();
}
