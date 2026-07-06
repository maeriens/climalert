package ar.edu.utn.frba.dds.climalert.dto;

import ar.edu.utn.frba.dds.climalert.entities.DataActual;
import ar.edu.utn.frba.dds.climalert.entities.Location;

public record ClimaResponseDto(
    Location location,
    DataActual current
) {
}
