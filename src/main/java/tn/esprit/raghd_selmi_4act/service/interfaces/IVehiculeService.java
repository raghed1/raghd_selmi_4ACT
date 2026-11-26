package tn.esprit.raghd_selmi_4act.service.interfaces;

import tn.esprit.raghd_selmi_4act.entities.StatutVehicule;
import tn.esprit.raghd_selmi_4act.entities.CategorieVehicule;
import java.math.BigDecimal;
import tn.esprit.raghd_selmi_4act.entities.Vehicule;

import java.util.List;

public interface IVehiculeService {

    List<Vehicule> retrieveAllVehicules();

    Vehicule retrieveVehicule(Long id);

    Vehicule addVehicule(Vehicule entity);

    Vehicule modifyVehicule(Vehicule entity);

    void removeVehicule(Long id);

    // ===== Atelier Keywords =====
    List<Vehicule> retrieveVehiculesByMarque(String marque);

    List<Vehicule> retrieveVehiculesByCategorie(CategorieVehicule categorie);

    List<Vehicule> retrieveVehiculesByStatut(StatutVehicule statut);

    List<Vehicule> retrieveVehiculesByMarqueContaining(String chaine);

    List<Vehicule> retrieveVehiculesByModeleStartingWith(String prefixe);

    List<Vehicule> retrieveVehiculesByTarifGreaterThan(BigDecimal tarif);

    List<Vehicule> retrieveVehiculesByTarifLessThan(BigDecimal tarif);

    List<Vehicule> retrieveVehiculesByTarifGreaterThanEqual(BigDecimal tarif);

    List<Vehicule> retrieveVehiculesByMarqueAndStatut(String marque, StatutVehicule statut);

    List<Vehicule> retrieveVehiculesByCategorieOrCategorie(CategorieVehicule c1, CategorieVehicule c2);

    List<Vehicule> retrieveVehiculesByMarqueAndTarifLessThan(String marque, BigDecimal tarif);

    List<Vehicule> retrieveVehiculesByStatutOrderByTarifAsc(StatutVehicule statut);

    List<Vehicule> retrieveAllVehiculesOrderByTarifDesc();
}
