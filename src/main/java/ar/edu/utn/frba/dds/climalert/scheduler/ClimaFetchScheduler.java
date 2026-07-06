package ar.edu.utn.frba.dds.climalert.scheduler;

import ar.edu.utn.frba.dds.climalert.services.ClimaService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ClimaFetchScheduler {

    private final ClimaService climaService;

    public ClimaFetchScheduler(ClimaService climaService) {
        this.climaService = climaService;
    }

    @Scheduled(cron = "0 */5 * * * *")
    public void fetchClima() {
        climaService.fetchClima();
    }
}
