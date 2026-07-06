package ar.edu.utn.frba.dds.climalert.services.impl;

import ar.edu.utn.frba.dds.climalert.dto.ClimaResponseDto;
import ar.edu.utn.frba.dds.climalert.entities.DatosClima;
import ar.edu.utn.frba.dds.climalert.repository.DatosClimaticosRepository;
import ar.edu.utn.frba.dds.climalert.services.ClimaService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.time.Instant;
import java.util.Optional;

@Service
public class ClimaServiceImpl implements ClimaService {

    private final DatosClimaticosRepository repository;
    private final RestTemplate restTemplate;

    @Value("${weather.api.base-url}")
    private String baseUrl;

    @Value("${weather.api.key}")
    private String apiKey;

    @Value("${weather.api.location}")
    private String location;

    public ClimaServiceImpl(DatosClimaticosRepository repository, RestTemplate restTemplate) {
        this.repository = repository;
        this.restTemplate = restTemplate;
    }

    @Override
    public void fetchClima() {
        if (apiKey == null || apiKey.isBlank()) return;
        // http://api.weatherapi.com/v1/current.json?key=XXXX&q=Buenos_Aires
        String url = UriComponentsBuilder
                .fromUriString(baseUrl + "/current.json")
                .queryParam("key", apiKey)
                .queryParam("q", location)
                .toUriString();

        ClimaResponseDto response = restTemplate.getForObject(url, ClimaResponseDto.class);

        if (response == null) {
            return;
        }
        // Paso del DTO a mi entidad acá
        DatosClima datos = new DatosClima(
                response.current().getTemp_c(),
                response.current().getHumidity(),
                response.location().getName(),
                Instant.now()
        );

        save(datos);
        System.out.println("Clima guardado: " + datos.getTemperatura() + "°C, " + datos.getHumedad() + "% humedad");
    }

    @Override
    public void save(DatosClima datos) {
        repository.save(datos);
    }

    @Override
    public Optional<DatosClima> findLatest() {
        return repository.findLatest();
    }
}
