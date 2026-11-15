package tn.esprit.autoloc.autolocapi.service;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.domain.Employe;
import tn.esprit.autoloc.autolocapi.repository.IAgenceRepository;
import tn.esprit.autoloc.autolocapi.repository.IEmployeRepository;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeServiceImpl implements IEmployeService {

    private final IEmployeRepository employeRepository;
    private final IAgenceRepository agenceRepository;

    @Override
    public Employe addEmploye(Employe employe) {
        return employeRepository.save(employe);
    }

    @Override
    public Employe updateEmploye(Employe employe) {
        return employeRepository.save(employe);
    }

    @Override
    public Employe retrieveEmploye(Long idEmploye) {
        Employe employe = employeRepository.findById(idEmploye).orElse(null);
        if (employe == null) {
            throw new RuntimeException("Employe introuvable avec l'id : " + idEmploye);
        }
        return employe;
    }

    @Override
    public List<Employe> retrieveAllEmployes() {
        return employeRepository.findAll();
    }

    @Override
    public void deleteEmploye(Long idEmploye) {
        employeRepository.deleteById(idEmploye);
    }


    @Override
    @Transactional
    public Employe affecterEmploye(Long idEmploye, Long idAgence) {
        Employe employe = employeRepository.findById(idEmploye).orElse(null);
        if (employe == null) {
            throw new RuntimeException("Employe introuvable avec l'id : " + idEmploye);
        }
        Agence agence = agenceRepository.findById(idAgence).orElse(null);
        if (agence == null) {
            throw new RuntimeException("Agence introuvable avec l'id : " + idAgence);
        }
        if (employe.getAgence() != null) {
            throw new RuntimeException("Cet employe appartient deja a une agence : desaffectez-le d'abord");
        }
        employe.setAgence(agence);
        return employeRepository.save(employe);
    }

    @Override
    @Transactional
    public Employe desaffecterEmploye(Long idEmploye) {
        Employe employe = employeRepository.findById(idEmploye).orElse(null);
        if (employe == null) {
            throw new RuntimeException("Employe introuvable avec l'id : " + idEmploye);
        }
        employe.setAgence(null);
        return employeRepository.save(employe);
    }
}