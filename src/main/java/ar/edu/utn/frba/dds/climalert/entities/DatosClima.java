package ar.edu.utn.frba.dds.climalert.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;

@Getter
@AllArgsConstructor
public class DatosClima {
    private float temperatura;
    private float humedad;
    private String ubicacion;
    private Instant timestamp;
}