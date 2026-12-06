package tn.esprit.autoloc.autolocapi.service;

import java.time.LocalDate;
import tn.esprit.autoloc.autolocapi.domain.Maintenance;
import java.util.List;

public interface IMaintenanceService {
    Maintenance addMaintenance(Maintenance maintenance);
    Maintenance updateMaintenance(Maintenance maintenance);
    Maintenance retrieveMaintenance(Long idMaintenance);
    List<Maintenance> retrieveAllMaintenances();
    void deleteMaintenance(Long idMaintenance);

    // ---------- Atelier Keywords ----------
    List<Maintenance> findByDateFinEntre(LocalDate debut, LocalDate fin); // 16
}
