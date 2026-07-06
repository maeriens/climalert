package ar.edu.utn.frba.dds.climalert.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class DataActual {
    private float temp_c;
    private float humidity;
}
