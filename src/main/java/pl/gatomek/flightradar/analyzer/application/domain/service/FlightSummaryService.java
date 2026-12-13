package pl.gatomek.flightradar.analyzer.application.domain.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pl.gatomek.flightradar.analyzer.application.domain.model.Flight;
import pl.gatomek.flightradar.analyzer.application.domain.model.FlightSummary;
import pl.gatomek.flightradar.analyzer.application.domain.model.Log;
import pl.gatomek.flightradar.analyzer.application.port.out.flight.QueryFlightPort;
import pl.gatomek.flightradar.analyzer.application.port.out.flightsummary.CommandFlightSummaryPort;
import pl.gatomek.flightradar.analyzer.application.port.out.log.QueryLogPort;

import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class FlightSummaryService {

    private final QueryLogPort queryLogPort;
    private final QueryFlightPort queryFlightPort;
    private final CommandFlightSummaryPort commandFlightSummaryPort;

    public void calc(UUID uuid) {

        Flight flight = queryFlightPort.getByUuid(uuid);
        if (flight != null) {
            Instant start = flight.getStart();
            Instant stop = flight.getStop();

            List<Log> logs = null;
            if( start != null && stop != null) {
                logs = queryLogPort.getLogs(flight.getIcao(), start, stop);
            }
            else if( start != null) {
                logs = queryLogPort.getLogs(flight.getIcao(), start);
            }
            else {
                log.error("No time borders for flight: {}", flight.getUuid());
            }

            if( logs != null) {
                Log first = logs.getFirst();
                Log last = logs.getLast();
                int duration = (int) Duration.between(first.getTimestamp(), last.getTimestamp()).toMinutes();

                FlightSummary summary = FlightSummary.builder()
                        .uuid(uuid)
                        .icao(flight.getIcao())
                        .start(start)
                        .stop(stop)
                        .logSize(logs.size())
                        .duration(duration)
                        .build();

                commandFlightSummaryPort.save(summary);
            }
        }
    }
}
