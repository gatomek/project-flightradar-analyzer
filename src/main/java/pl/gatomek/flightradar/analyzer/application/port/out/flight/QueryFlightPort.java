package pl.gatomek.flightradar.analyzer.application.port.out.flight;

import pl.gatomek.flightradar.analyzer.application.domain.model.Flight;

import java.util.List;
import java.util.UUID;

public interface QueryFlightPort {
    Flight getCurrentFlightForIcao(String icao);
    Flight getByUuid(UUID uuid);
    List<Flight> getCurrentFlights();
}
