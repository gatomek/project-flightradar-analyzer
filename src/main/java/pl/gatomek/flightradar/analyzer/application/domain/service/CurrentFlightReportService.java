package pl.gatomek.flightradar.analyzer.application.domain.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.gatomek.flightradar.analyzer.application.domain.model.Flight;
import pl.gatomek.flightradar.analyzer.application.domain.model.FlightPosition;
import pl.gatomek.flightradar.analyzer.application.domain.model.FlightReport;
import pl.gatomek.flightradar.analyzer.application.domain.model.Log;
import pl.gatomek.flightradar.analyzer.application.port.in.CurrentFlightReportUseCase;
import pl.gatomek.flightradar.analyzer.application.port.out.flight.QueryFlightPort;
import pl.gatomek.flightradar.analyzer.application.port.out.log.QueryLogPort;

import java.util.List;

@RequiredArgsConstructor
@Service
public class CurrentFlightReportService implements CurrentFlightReportUseCase {

    private final QueryFlightPort queryFlightPort;
    private final QueryLogPort queryLogPort;

    @Transactional(readOnly = true)
    @Override
    public FlightReport getFlightReport(String icao) {
        FlightReport report = new FlightReport(icao);

        Flight currentFlight = queryFlightPort.getCurrentFlightForIcao(icao);
        if (currentFlight != null) {
            report.setFlightId(currentFlight.getFlightId());
            List<Log> logs = queryLogPort.getLogs(icao, currentFlight.getStart());
            List<FlightPosition> route = logs.stream()
                    .map(l -> new FlightPosition(l.getTimestamp(), l.getLatitude(), l.getLongitude()))
                    .toList();
            report.setRoute(route);
        }

        return report;
    }
}
