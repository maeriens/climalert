package ar.edu.utn.frba.dds.climalert.services.impl;

import ar.edu.utn.frba.dds.climalert.entities.DatosClima;
import ar.edu.utn.frba.dds.climalert.services.AlertaService;
import ar.edu.utn.frba.dds.climalert.services.ClimaService;
import ar.edu.utn.frba.dds.climalert.services.NotificacionService;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AlertaServiceImpl implements AlertaService {

    private final ClimaService climaService;
    private final NotificacionService notificacionService;

    // Por ahí esto también podría meterlo como config?
    private float tempThreshold = 35;
    private float humidityThreshold = 60;

    private boolean alertaActiva = false;

    public AlertaServiceImpl(ClimaService climaService, NotificacionService notificacionService) {
        this.climaService = climaService;
        this.notificacionService = notificacionService;
    }

    @Override
    public void evaluarAlertas() {
        Optional<DatosClima> ultimoDato = climaService.findLatest();
        // Si no tengo datos, no hago nada. Si el último es crítico, lo mando.
        // Internamente trackeo si hay una alerta activa para no spammear
        if (ultimoDato.isEmpty()) {
            return;
        }

        DatosClima datos = ultimoDato.get();
        boolean esCritico = esCritico(datos);

        if (esCritico && !alertaActiva) {
            System.out.println("ALERTA: temp=" + datos.getTemperatura() + "°C, humedad=" + datos.getHumedad() + "%");
            notificacionService.enviarAlerta(datos);
            alertaActiva = true;
        } else if (!esCritico && alertaActiva) {
            // la desactivo. Podría alertar que se normalizó?
            alertaActiva = false;
        }

        // Ya hubo alerta no hago nada.
    }

    private boolean esCritico(DatosClima datos) {
        return datos.getTemperatura() > tempThreshold && datos.getHumedad() > humidityThreshold;
    }
}
