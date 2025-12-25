package emsi.iir.alertservice.controller;

import emsi.iir.alertservice.dto.AlertDTO;
import emsi.iir.alertservice.model.Alert;
import emsi.iir.alertservice.service.AlertService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alerts")
@CrossOrigin("*")
public class AlertController {

    private final AlertService alertService;

    public AlertController(AlertService alertService) {
        this.alertService = alertService;
    }

    // Endpoint pour vérifier et sauvegarder une alerte
    @PostMapping("/check")
    public Alert checkAlert(@RequestBody AlertDTO dto) {
        return alertService.saveAlert(dto);
    }

    // Endpoint pour récupérer toutes les alertes
    @GetMapping
    public List<Alert> getAllAlerts() {
        return alertService.getAllAlerts();
    }

    // Endpoint pour récupérer les alertes d'une ville
    @GetMapping("/{city}")
    public List<Alert> getAlertsByCity(@PathVariable String city) {
        return alertService.getAlertsByCity(city);
    }
}
