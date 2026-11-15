package pl.gatomek.flightradar.analyzer.application.port.out.flight;

import pl.gatomek.flightradar.analyzer.application.domain.model.Flight;

import java.util.UUID;

public interface QueryFlightPort {
    Flight getLastFlightForIcao(String icao);
    Flight getByUuid(UUID uuid);
}
