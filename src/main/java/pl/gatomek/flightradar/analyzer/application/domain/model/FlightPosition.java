package pl.gatomek.flightradar.analyzer.application.domain.model;

import java.math.BigDecimal;
import java.time.Instant;

public record FlightPosition(
        Instant timestamp,
        BigDecimal latitude,
        BigDecimal longitude) {
}
