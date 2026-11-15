package pl.gatomek.flightradar.analyzer.application.domain.model;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Setter
@Getter
public class FlightBorderLog {
    private Long id;
    private String icao;
    private String flightId;
    private Instant timestamp;
    private Instant prevTimestamp;
    private Integer delta;
}
