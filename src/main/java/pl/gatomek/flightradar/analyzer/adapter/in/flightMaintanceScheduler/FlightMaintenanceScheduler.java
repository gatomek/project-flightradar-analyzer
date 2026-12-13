package pl.gatomek.flightradar.analyzer.adapter.in.flightMaintanceScheduler;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import pl.gatomek.flightradar.analyzer.application.port.in.MaintainFlightUseCase;

import java.util.concurrent.TimeUnit;

@RequiredArgsConstructor
@Component
public class FlightMaintenanceScheduler {

    private final MaintainFlightUseCase maintainFlightUseCase;

    @Scheduled(fixedDelay = 1, timeUnit = TimeUnit.MINUTES)
    public void scheduleTask() {
        maintainFlightUseCase.maintainFlights();
    }
}
