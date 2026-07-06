package ar.edu.utn.frba.dds.climalert.repository;

import ar.edu.utn.frba.dds.climalert.entities.DatosClima;

import java.util.Optional;

public interface DatosClimaticosRepository {

    void save(DatosClima datos);

    Optional<DatosClima> findLatest();
}
