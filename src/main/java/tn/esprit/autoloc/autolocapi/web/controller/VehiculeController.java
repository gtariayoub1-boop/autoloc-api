package tn.esprit.autoloc.autolocapi.web.controller;

import tn.esprit.autoloc.autolocapi.domain.CategorieVehicule;
import tn.esprit.autoloc.autolocapi.domain.StatutVehicule;
import java.math.BigDecimal;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.service.IVehiculeService;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/vehicule")
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    @GetMapping("/retrieve-all-vehicules")
    public List<Vehicule> getVehicules() {
        return vehiculeService.retrieveAllVehicules();
    }

    @GetMapping("/retrieve-vehicule/{vehicule-id}")
    public Vehicule retrieveVehicule(@PathVariable("vehicule-id") Long vehiculeId) {
        return vehiculeService.retrieveVehicule(vehiculeId);
    }

    @PostMapping("/add-vehicule")
    public Vehicule addVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.addVehicule(vehicule);
    }

    @PutMapping("/modify-vehicule")
    public Vehicule modifyVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.updateVehicule(vehicule);
    }

    @DeleteMapping("/remove-vehicule/{vehicule-id}")
    public void removeVehicule(@PathVariable("vehicule-id") Long vehiculeId) {
        vehiculeService.deleteVehicule(vehiculeId);
    }

    @PutMapping("/affecter-vehicule/{vehicule-id}/{agence-id}")
    public Vehicule affecterVehicule(@PathVariable("vehicule-id") Long vehiculeId,
                                     @PathVariable("agence-id") Long agenceId) {
        return vehiculeService.affecterVehicule(vehiculeId, agenceId);
    }

    @PutMapping("/affecter-equipement/{vehicule-id}/{equipement-id}")
    public Vehicule affecterEquipement(@PathVariable("vehicule-id") Long vehiculeId,
                                       @PathVariable("equipement-id") Long equipementId) {
        return vehiculeService.affecterEquipement(vehiculeId, equipementId);
    }

    @PutMapping("/desaffecter-equipement/{vehicule-id}/{equipement-id}")
    public Vehicule desaffecterEquipement(@PathVariable("vehicule-id") Long vehiculeId,
                                          @PathVariable("equipement-id") Long equipementId) {
        return vehiculeService.desaffecterEquipement(vehiculeId, equipementId);
    }

    // ======================= Atelier Keywords =======================

    // 1. GET /vehicule/marque/Peugeot
    @GetMapping("/marque/{marque}")
    public List<Vehicule> parMarque(@PathVariable("marque") String marque) {
        return vehiculeService.findByMarque(marque);
    }

    // 2. GET /vehicule/categorie/SUV
    @GetMapping("/categorie/{categorie}")
    public List<Vehicule> parCategorie(@PathVariable("categorie") CategorieVehicule categorie) {
        return vehiculeService.findByCategorie(categorie);
    }

    // 3. GET /vehicule/disponibles
    @GetMapping("/disponibles")
    public List<Vehicule> disponibles() {
        return vehiculeService.findByStatut(StatutVehicule.DISPONIBLE);
    }

    // 5. GET /vehicule/marque-contient?chaine=eug
    @GetMapping("/marque-contient")
    public List<Vehicule> marqueContient(@RequestParam("chaine") String chaine) {
        return vehiculeService.findByMarqueContenant(chaine);
    }

    // 6. GET /vehicule/modele-commence?prefixe=20
    @GetMapping("/modele-commence")
    public List<Vehicule> modeleCommence(@RequestParam("prefixe") String prefixe) {
        return vehiculeService.findByModeleCommencantPar(prefixe);
    }

    // 8. GET /vehicule/tarif-superieur?montant=100
    @GetMapping("/tarif-superieur")
    public List<Vehicule> tarifSuperieur(@RequestParam(value = "montant", defaultValue = "100") BigDecimal montant) {
        return vehiculeService.findByTarifSuperieurA(montant);
    }

    // 9. GET /vehicule/tarif-inferieur?montant=50
    @GetMapping("/tarif-inferieur")
    public List<Vehicule> tarifInferieur(@RequestParam(value = "montant", defaultValue = "50") BigDecimal montant) {
        return vehiculeService.findByTarifInferieurA(montant);
    }

    // 10. GET /vehicule/tarif-min?montant=80
    @GetMapping("/tarif-min")
    public List<Vehicule> tarifSuperieurOuEgal(@RequestParam(value = "montant", defaultValue = "80") BigDecimal montant) {
        return vehiculeService.findByTarifSuperieurOuEgalA(montant);
    }

    // 11. GET /vehicule/marque/Peugeot/disponibles
    @GetMapping("/marque/{marque}/disponibles")
    public List<Vehicule> marqueDisponibles(@PathVariable("marque") String marque) {
        return vehiculeService.findByMarqueEtStatut(marque, StatutVehicule.DISPONIBLE);
    }

    // 12. GET /vehicule/suv-ou-berline
    @GetMapping("/suv-ou-berline")
    public List<Vehicule> suvOuBerline() {
        return vehiculeService.findByCategorieOuCategorie(CategorieVehicule.SUV, CategorieVehicule.BERLINE);
    }

    // 13. GET /vehicule/marque/Peugeot/tarif-inferieur?montant=100
    @GetMapping("/marque/{marque}/tarif-inferieur")
    public List<Vehicule> marqueTarifInferieur(@PathVariable("marque") String marque,
                                               @RequestParam(value = "montant", defaultValue = "100") BigDecimal montant) {
        return vehiculeService.findByMarqueEtTarifInferieurA(marque, montant);
    }

    // 17. GET /vehicule/disponibles/tri-tarif-croissant
    @GetMapping("/disponibles/tri-tarif-croissant")
    public List<Vehicule> disponiblesTriTarifCroissant() {
        return vehiculeService.findByStatutTriesParTarifCroissant(StatutVehicule.DISPONIBLE);
    }

    // 18. GET /vehicule/tri-tarif-decroissant
    @GetMapping("/tri-tarif-decroissant")
    public List<Vehicule> triTarifDecroissant() {
        return vehiculeService.findAllTriesParTarifDecroissant();
    }

    // ======================= Atelier JPQL =======================

    // 1. GET /vehicule/agence/1
    @GetMapping("/agence/{idAgence}")
    public List<Vehicule> getVehiculesByAgence(@PathVariable("idAgence") Long idAgence) {
        return vehiculeService.getVehiculesByAgence(idAgence);
    }
}
