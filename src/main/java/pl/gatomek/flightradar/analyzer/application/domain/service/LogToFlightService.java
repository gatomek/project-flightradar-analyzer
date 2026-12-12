package pl.gatomek.flightradar.analyzer.application.domain.service;

import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import pl.gatomek.flightradar.analyzer.application.domain.model.BusCoordinator;
import pl.gatomek.flightradar.analyzer.application.domain.model.CalcFlightSummaryMessage;
import pl.gatomek.flightradar.analyzer.application.domain.model.Flight;
import pl.gatomek.flightradar.analyzer.application.domain.model.FlightBorderLog;
import pl.gatomek.flightradar.analyzer.application.port.out.flight.CommandFlightPort;
import pl.gatomek.flightradar.analyzer.application.port.out.flight.QueryFlightPort;
import pl.gatomek.flightradar.analyzer.application.port.out.log.QueryLogPort;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class LogToFlightService {

    private final QueryLogPort queryLogPort;
    private final CommandFlightPort commandFlightPort;
    private final QueryFlightPort queryFlightPort;
    private final ApplicationEventPublisher applicationEventPublisher;
    private final BusCoordinator busCoordinator;

    public void processLog(String icao) {
        Flight lastFlight = queryFlightPort.getLastFlightForIcao(icao);
        List<Flight> flights = new ArrayList<>();
        List<FlightBorderLog> borderLogs;

        if (lastFlight != null) {
            Instant start = lastFlight.getStart();
            borderLogs = queryLogPort.getFlightBorderLogsForIcao(icao, start);
            borderLogs.removeFirst();
            flights.add(lastFlight);
        } else {
            borderLogs = queryLogPort.getFlightBorderLogsForIcao(icao);
        }

        for (FlightBorderLog current : borderLogs) {
            if (lastFlight != null) {
                lastFlight.setStop(current.getPrevTimestamp());
            }

            Flight flight = Flight.builder()
                    .icao(icao)
                    .uuid(UUID.randomUUID())
                    .flightId(current.getFlightId())
                    .start(current.getTimestamp())
                    .build();
            flights.add(flight);

            lastFlight = flight;
        }

        if (!borderLogs.isEmpty()) {
            commandFlightPort.saveAll(flights);
        }

        if (!flights.isEmpty()) {
            busCoordinator.addToFlightCounter(flights.size());
            flights.forEach(f -> applicationEventPublisher.publishEvent(CalcFlightSummaryMessage.of(f.getUuid())));
        }
    }
}
