package tn.esprit.autoloc.autolocapi.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.domain.Employe;
import tn.esprit.autoloc.autolocapi.service.IEmployeService;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/employe")
public class EmployeController {

    private final IEmployeService employeService;

    @GetMapping("/retrieve-all-employes")
    public List<Employe> getEmployes() {
        return employeService.retrieveAllEmployes();
    }

    @GetMapping("/retrieve-employe/{employe-id}")
    public Employe retrieveEmploye(@PathVariable("employe-id") Long employeId) {
        return employeService.retrieveEmploye(employeId);
    }

    @PostMapping("/add-employe")
    public Employe addEmploye(@RequestBody Employe employe) {
        return employeService.addEmploye(employe);
    }

    @PutMapping("/modify-employe")
    public Employe modifyEmploye(@RequestBody Employe employe) {
        return employeService.updateEmploye(employe);
    }

    @DeleteMapping("/remove-employe/{employe-id}")
    public void removeEmploye(@PathVariable("employe-id") Long employeId) {
        employeService.deleteEmploye(employeId);
    }

    @PutMapping("/affecter-employe/{employe-id}/{agence-id}")
    public Employe affecterEmploye(@PathVariable("employe-id") Long employeId,
                                   @PathVariable("agence-id") Long agenceId) {
        return employeService.affecterEmploye(employeId, agenceId);
    }

    @PutMapping("/desaffecter-employe/{employe-id}")
    public Employe desaffecterEmploye(@PathVariable("employe-id") Long employeId) {
        return employeService.desaffecterEmploye(employeId);
    }
}