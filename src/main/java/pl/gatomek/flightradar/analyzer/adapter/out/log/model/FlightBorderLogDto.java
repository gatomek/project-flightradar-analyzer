package pl.gatomek.flightradar.analyzer.adapter.out.log.model;

import java.math.BigDecimal;
import java.time.Instant;

public record FlightBorderLogDto(
    Long id,
    String icao,
    String flight,
    Instant timestamp,
    Instant prevTimestamp,
    BigDecimal delta
) {
}
