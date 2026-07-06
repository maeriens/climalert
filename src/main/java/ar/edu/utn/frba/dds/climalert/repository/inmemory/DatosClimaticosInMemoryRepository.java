package ar.edu.utn.frba.dds.climalert.repository.inmemory;

import ar.edu.utn.frba.dds.climalert.entities.DatosClima;
import ar.edu.utn.frba.dds.climalert.repository.DatosClimaticosRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class DatosClimaticosInMemoryRepository implements DatosClimaticosRepository {

    private List<DatosClima> datosClimaList = new ArrayList<>();

    @Override
    public void save(DatosClima datos) {
        datosClimaList.add(datos);
    }

    @Override
    public Optional<DatosClima> findLatest() {
        if (datosClimaList.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(datosClimaList.getLast());
    }

}
