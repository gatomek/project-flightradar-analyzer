package pl.gatomek.flightradar.analyzer.application.domain.model;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.List;

@Getter
@Setter
public class FlightReport {
    public FlightReport(String icao) {
        this.icao = icao;
    }

    private String icao;
    private String flightId;
    private Instant start;
    private List<FlightPosition> route;
}
