package pl.gatomek.flightradar.analyzer.application.port.out.flightsummary;

import pl.gatomek.flightradar.analyzer.application.domain.model.FlightSummary;

public interface CommandFlightSummaryPort {
    void save(FlightSummary summary);
}
