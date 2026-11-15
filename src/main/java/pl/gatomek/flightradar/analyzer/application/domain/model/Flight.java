package pl.gatomek.flightradar.analyzer.application.domain.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@Builder
public class Flight {
    private Long id;
    private String icao;
    private UUID uuid;
    private String flightId;
    private Instant start;
    private Instant stop;
}
