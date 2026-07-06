package ar.edu.utn.frba.dds.climalert.scheduler;

import ar.edu.utn.frba.dds.climalert.services.AlertaService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ClimaAlertScheduler {

    private final AlertaService alertaService;

    public ClimaAlertScheduler(AlertaService alertaService) {
        this.alertaService = alertaService;
    }

    @Scheduled(cron = "0 * * * * *")
    public void evaluarAlertas() {
        alertaService.evaluarAlertas();
    }
}
