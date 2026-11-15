package pl.gatomek.flightradar.analyzer.application.domain.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Builder
@Getter
@Setter
public class FlightSummary {
    private UUID uuid;
    private String icao;
    private Instant start;
    private Instant stop;
    private Integer logSize;
    private Integer duration;
}
