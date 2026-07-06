package ar.edu.utn.frba.dds.climalert.services.impl;

import ar.edu.utn.frba.dds.climalert.adapter.MailSender;
import ar.edu.utn.frba.dds.climalert.entities.DatosClima;
import ar.edu.utn.frba.dds.climalert.services.NotificacionService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Arrays;

@Service
public class NotificacionServiceImpl implements NotificacionService {

    private final MailSender mailSender;

    @Value("${climalert.alert.emails}")
    private String destinatarios;

    @Value("${spring.mail.username}")
    private String remitente;

    public NotificacionServiceImpl(MailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Override
    public void enviarAlerta(DatosClima datos) {
        if (remitente == null || remitente.isBlank()) {
            System.out.println("Falta el MAIL_USERNAME");
            return;
        }

        String[] to = Arrays.stream(destinatarios.split(","))
                .map(String::trim)
                .toArray(String[]::new);
        String subject = "ALERTA CLIMÁTICA - " + datos.getUbicacion();
        String body = armarCuerpo(datos);
        mailSender.enviar(remitente, to, subject, body);
        System.out.println("Mail de alerta enviado a " + destinatarios);
    }

    private String armarCuerpo(DatosClima datos) {
        return """
                Se detectaron condiciones climáticas críticas.
                
                Ubicación: %s
                Temperatura: %s°C
                Humedad: %s%%
                Registrado: %s
                """.formatted(
                datos.getUbicacion(),
                datos.getTemperatura(),
                datos.getHumedad(),
                datos.getTimestamp()
        );
    }
}
