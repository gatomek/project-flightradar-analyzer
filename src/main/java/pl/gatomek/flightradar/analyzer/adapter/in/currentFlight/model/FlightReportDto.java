package pl.gatomek.flightradar.analyzer.adapter.in.currentFlight.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.List;

@Getter
@Setter
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class FlightReportDto {
    private String icao;
    private String flightId;
    private Instant start;
    private List<FlightPositionDto> route;
}
