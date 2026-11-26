package tn.esprit.raghd_selmi_4act.controller;

import tn.esprit.raghd_selmi_4act.entities.StatutVehicule;
import tn.esprit.raghd_selmi_4act.entities.CategorieVehicule;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.raghd_selmi_4act.entities.Vehicule;
import tn.esprit.raghd_selmi_4act.service.interfaces.IVehiculeService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/vehicule")
public class VehiculeRestController {

    private final IVehiculeService vehiculeService;

    // http://localhost:8090/autoloc/vehicule/retrieve-all-vehicules
    @GetMapping("/retrieve-all-vehicules")
    public List<Vehicule> getVehicules() {
        List<Vehicule> listVehicules = vehiculeService.retrieveAllVehicules();
        return listVehicules;
    }

    // http://localhost:8090/autoloc/vehicule/retrieve-vehicule/1
    @GetMapping("/retrieve-vehicule/{vehicule-id}")
    public Vehicule retrieveVehicule(@PathVariable("vehicule-id") Long vehiculeId) {
        Vehicule vehicule = vehiculeService.retrieveVehicule(vehiculeId);
        return vehicule;
    }

    // http://localhost:8090/autoloc/vehicule/add-vehicule
    @PostMapping("/add-vehicule")
    public Vehicule addVehicule(@RequestBody Vehicule c) {
        Vehicule vehicule = vehiculeService.addVehicule(c);
        return vehicule;
    }

    // http://localhost:8090/autoloc/vehicule/remove-vehicule/1
    @DeleteMapping("/remove-vehicule/{vehicule-id}")
    public void removeVehicule(@PathVariable("vehicule-id") Long vehiculeId) {
        vehiculeService.removeVehicule(vehiculeId);
    }

    // http://localhost:8090/autoloc/vehicule/modify-vehicule
    @PutMapping("/modify-vehicule")
    public Vehicule modifyVehicule(@RequestBody Vehicule c) {
        Vehicule vehicule = vehiculeService.modifyVehicule(c);
        return vehicule;
    }

    // ===== Atelier Keywords =====

    // 1. http://localhost:8090/autoloc/vehicule/retrieve-by-marque/Renault
    @GetMapping("/retrieve-by-marque/{marque}")
    public List<Vehicule> getVehiculesByMarque(@PathVariable("marque") String marque) {
        return vehiculeService.retrieveVehiculesByMarque(marque);
    }

    // 2. http://localhost:8090/autoloc/vehicule/retrieve-by-categorie/SUV
    @GetMapping("/retrieve-by-categorie/{categorie}")
    public List<Vehicule> getVehiculesByCategorie(@PathVariable("categorie") CategorieVehicule categorie) {
        return vehiculeService.retrieveVehiculesByCategorie(categorie);
    }

    // 3. http://localhost:8090/autoloc/vehicule/retrieve-by-statut/DISPONIBLE
    @GetMapping("/retrieve-by-statut/{statut}")
    public List<Vehicule> getVehiculesByStatut(@PathVariable("statut") StatutVehicule statut) {
        return vehiculeService.retrieveVehiculesByStatut(statut);
    }

    // 5. http://localhost:8090/autoloc/vehicule/retrieve-by-marque-containing/ren
    @GetMapping("/retrieve-by-marque-containing/{chaine}")
    public List<Vehicule> getVehiculesByMarqueContaining(@PathVariable("chaine") String chaine) {
        return vehiculeService.retrieveVehiculesByMarqueContaining(chaine);
    }

    // 6. http://localhost:8090/autoloc/vehicule/retrieve-by-modele-starting-with/Cl
    @GetMapping("/retrieve-by-modele-starting-with/{prefixe}")
    public List<Vehicule> getVehiculesByModeleStartingWith(@PathVariable("prefixe") String prefixe) {
        return vehiculeService.retrieveVehiculesByModeleStartingWith(prefixe);
    }

    // 8. http://localhost:8090/autoloc/vehicule/retrieve-by-tarif-greater-than/100
    @GetMapping("/retrieve-by-tarif-greater-than/{tarif}")
    public List<Vehicule> getVehiculesByTarifGreaterThan(@PathVariable("tarif") BigDecimal tarif) {
        return vehiculeService.retrieveVehiculesByTarifGreaterThan(tarif);
    }

    // 9. http://localhost:8090/autoloc/vehicule/retrieve-by-tarif-less-than/50
    @GetMapping("/retrieve-by-tarif-less-than/{tarif}")
    public List<Vehicule> getVehiculesByTarifLessThan(@PathVariable("tarif") BigDecimal tarif) {
        return vehiculeService.retrieveVehiculesByTarifLessThan(tarif);
    }

    // 10. http://localhost:8090/autoloc/vehicule/retrieve-by-tarif-greater-than-equal/80
    @GetMapping("/retrieve-by-tarif-greater-than-equal/{tarif}")
    public List<Vehicule> getVehiculesByTarifGreaterThanEqual(@PathVariable("tarif") BigDecimal tarif) {
        return vehiculeService.retrieveVehiculesByTarifGreaterThanEqual(tarif);
    }

    // 11. http://localhost:8090/autoloc/vehicule/retrieve-by-marque-and-statut?marque=Renault&statut=DISPONIBLE
    @GetMapping("/retrieve-by-marque-and-statut")
    public List<Vehicule> getVehiculesByMarqueAndStatut(@RequestParam("marque") String marque,
                                                        @RequestParam("statut") StatutVehicule statut) {
        return vehiculeService.retrieveVehiculesByMarqueAndStatut(marque, statut);
    }

    // 12. http://localhost:8090/autoloc/vehicule/retrieve-by-categorie-or-categorie?categorie1=SUV&categorie2=BERLINE
    @GetMapping("/retrieve-by-categorie-or-categorie")
    public List<Vehicule> getVehiculesByCategorieOrCategorie(@RequestParam("categorie1") CategorieVehicule categorie1,
                                                             @RequestParam("categorie2") CategorieVehicule categorie2) {
        return vehiculeService.retrieveVehiculesByCategorieOrCategorie(categorie1, categorie2);
    }

    // 13. http://localhost:8090/autoloc/vehicule/retrieve-by-marque-and-tarif-less-than?marque=Renault&tarif=100
    @GetMapping("/retrieve-by-marque-and-tarif-less-than")
    public List<Vehicule> getVehiculesByMarqueAndTarifLessThan(@RequestParam("marque") String marque,
                                                               @RequestParam("tarif") BigDecimal tarif) {
        return vehiculeService.retrieveVehiculesByMarqueAndTarifLessThan(marque, tarif);
    }

    // 17. http://localhost:8090/autoloc/vehicule/retrieve-disponibles-order-by-tarif-asc
    @GetMapping("/retrieve-disponibles-order-by-tarif-asc")
    public List<Vehicule> getVehiculesDisponiblesOrderByTarifAsc() {
        return vehiculeService.retrieveVehiculesByStatutOrderByTarifAsc(StatutVehicule.DISPONIBLE);
    }

    // 18. http://localhost:8090/autoloc/vehicule/retrieve-all-order-by-tarif-desc
    @GetMapping("/retrieve-all-order-by-tarif-desc")
    public List<Vehicule> getVehiculesOrderByTarifDesc() {
        return vehiculeService.retrieveAllVehiculesOrderByTarifDesc();
    }
}
