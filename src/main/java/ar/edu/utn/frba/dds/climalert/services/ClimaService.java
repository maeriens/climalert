package ar.edu.utn.frba.dds.climalert.services;

import ar.edu.utn.frba.dds.climalert.entities.DatosClima;

import java.util.Optional;

public interface ClimaService {

    void fetchClima();

    void save(DatosClima datos);

    Optional<DatosClima> findLatest();
}
