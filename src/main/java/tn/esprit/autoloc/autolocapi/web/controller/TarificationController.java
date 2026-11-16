package tn.esprit.autoloc.autolocapi.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.service.IVehiculeService;
import tn.esprit.autoloc.autolocapi.service.tarification.TarificationService;

import java.util.Set;

@RestController
@RequiredArgsConstructor
@RequestMapping("/tarification")
public class TarificationController {

    private final IVehiculeService vehiculeService;
    private final TarificationService tarificationService;

    // Exemple : GET /tarification/calculer/1?jours=5&type=weekend
    @GetMapping("/calculer/{vehicule-id}")
    public double calculerTarif(@PathVariable("vehicule-id") Long vehiculeId,
                                @RequestParam("jours") int jours,
                                @RequestParam(value = "type", defaultValue = "standard") String type) {
        Vehicule vehicule = vehiculeService.retrieveVehicule(vehiculeId);
        return tarificationService.calculer(type, vehicule.getTarifJournalier().doubleValue(), jours);
    }

    @GetMapping("/types")
    public Set<String> typesDisponibles() {
        return tarificationService.typesDisponibles();
    }
}
