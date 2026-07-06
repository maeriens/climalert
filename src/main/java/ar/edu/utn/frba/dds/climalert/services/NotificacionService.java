package ar.edu.utn.frba.dds.climalert.services;

import ar.edu.utn.frba.dds.climalert.entities.DatosClima;

public interface NotificacionService {

    void enviarAlerta(DatosClima datos);
}
