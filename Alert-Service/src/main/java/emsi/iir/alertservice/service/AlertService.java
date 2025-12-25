package emsi.iir.alertservice.service;

import emsi.iir.alertservice.dto.AlertDTO;
import emsi.iir.alertservice.model.Alert;
import emsi.iir.alertservice.repository.AlertRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlertService {

    private final AlertRepository repository;

    public AlertService(AlertRepository repository) {
        this.repository = repository;
    }

    // Sauvegarde une alerte à partir du DTO reçu
    public Alert saveAlert(AlertDTO dto) {
        if (dto == null || dto.getCity() == null || dto.getType() == null || dto.getMessage() == null) {
            return null; // validation minimale
        }

        Alert alert = new Alert(dto.getCity(), dto.getType(), dto.getMessage());
        return repository.save(alert);
    }
    public List<Alert> getAllAlerts() {
        return repository.findAll();
    }

    public List<Alert> getAlertsByCity(String city) {
        return repository.findByCity(city);
    }

}
