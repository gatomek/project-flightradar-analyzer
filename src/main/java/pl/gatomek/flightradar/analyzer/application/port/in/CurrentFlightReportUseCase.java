package pl.gatomek.flightradar.analyzer.application.port.in;

import pl.gatomek.flightradar.analyzer.application.domain.model.FlightReport;

public interface CurrentFlightReportUseCase {
    FlightReport getFlightReport(String icao);
}
