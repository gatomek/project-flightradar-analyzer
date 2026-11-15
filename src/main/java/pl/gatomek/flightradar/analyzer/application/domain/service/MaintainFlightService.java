package pl.gatomek.flightradar.analyzer.application.domain.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.gatomek.flightradar.analyzer.application.domain.model.BusCoordinator;
import pl.gatomek.flightradar.analyzer.application.domain.model.CalcFlightSummaryMessage;
import pl.gatomek.flightradar.analyzer.application.domain.model.Flight;
import pl.gatomek.flightradar.analyzer.application.domain.model.Log;
import pl.gatomek.flightradar.analyzer.application.port.in.MaintainFlightUseCase;
import pl.gatomek.flightradar.analyzer.application.port.out.flight.CommandFlightPort;
import pl.gatomek.flightradar.analyzer.application.port.out.flight.QueryFlightPort;
import pl.gatomek.flightradar.analyzer.application.port.out.log.QueryLogPort;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@RequiredArgsConstructor
@Service
public class MaintainFlightService implements MaintainFlightUseCase {

    private final QueryFlightPort queryFlightPort;
    private final CommandFlightPort commandFlightPort;
    private final QueryLogPort queryLogPort;
    private final ApplicationEventPublisher applicationEventPublisher;
    private final BusCoordinator busCoordinator;

    @Transactional
    @Override
    public void maintainFlights() {
        Instant now = Instant.now();

        List<Flight> currentFlights = queryFlightPort.getCurrentFlights();
        List<Flight> updatedFlights = new ArrayList<>(currentFlights.size());

        for (Flight flight : currentFlights) {
            Log log = queryLogPort.getLastLog(flight.getIcao(), flight.getStart());
            Instant timestamp = log.getTimestamp();

            long duration = Duration.between(timestamp, now).toMinutes();
            if (duration > 30) {
                flight.setStop(timestamp);
                updatedFlights.add(flight);
            }
        }

        commandFlightPort.saveAll(updatedFlights);

        updatedFlights.forEach(f -> {
            try {
                applicationEventPublisher.publishEvent(CalcFlightSummaryMessage.of(f.getUuid()));
                busCoordinator.incrementFlightCounter();
            } catch (Exception ex) {
                log.error("Exception: ", ex);
            }
        });
    }
}
