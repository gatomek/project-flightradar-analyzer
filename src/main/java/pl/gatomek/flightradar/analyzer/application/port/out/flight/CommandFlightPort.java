package pl.gatomek.flightradar.analyzer.application.port.out.flight;

import pl.gatomek.flightradar.analyzer.application.domain.model.Flight;

import java.util.List;

public interface CommandFlightPort {
    void saveAll(List<Flight> flights);
}
