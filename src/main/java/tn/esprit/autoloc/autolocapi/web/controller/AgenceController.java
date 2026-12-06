package tn.esprit.autoloc.autolocapi.web.controller;

import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.service.IAgenceService;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/agence")
public class AgenceController {

    private final IAgenceService agenceService;

    @GetMapping("/retrieve-all-agences")
    public List<Agence> getAgences() {
        return agenceService.retrieveAllAgences();
    }

    @GetMapping("/retrieve-agence/{agence-id}")
    public Agence retrieveAgence(@PathVariable("agence-id") Long agenceId) {
        return agenceService.retrieveAgence(agenceId);
    }

    @PostMapping("/add-agence")
    public Agence addAgence(@RequestBody Agence agence) {
        return agenceService.addAgence(agence);
    }

    @PutMapping("/modify-agence")
    public Agence modifyAgence(@RequestBody Agence agence) {
        return agenceService.updateAgence(agence);
    }

    @DeleteMapping("/remove-agence/{agence-id}")
    public void removeAgence(@PathVariable("agence-id") Long agenceId) {
        agenceService.deleteAgence(agenceId);
    }

    // ======================= Atelier Keywords =======================

    // 4. GET /agence/ville/Tunis
    @GetMapping("/ville/{ville}")
    public List<Agence> parVille(@PathVariable("ville") String ville) {
        return agenceService.findByVille(ville);
    }

    // 7. GET /agence/nom-termine?suffixe=Centre
    @GetMapping("/nom-termine")
    public List<Agence> nomTermine(@RequestParam("suffixe") String suffixe) {
        return agenceService.findByNomSeTerminantPar(suffixe);
    }

    // ======================= Atelier JPQL =======================

    // 3. GET /agence/count-vehicules
    @GetMapping("/count-vehicules")
    public List<Map<String, Object>> countVehiculesByAgence() {
        return agenceService.countVehiculesByAgence();
    }
}
