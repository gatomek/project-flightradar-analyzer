package pl.gatomek.flightradar.analyzer.application.bus;

import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import pl.gatomek.flightradar.analyzer.application.domain.model.BusCoordinator;
import pl.gatomek.flightradar.analyzer.application.domain.service.LogToFlightService;

@RequiredArgsConstructor
@Component
public class IcaoMessageListener {

    private final LogToFlightService logToFlightService;
    private final BusCoordinator busCoordinator;

    @Async("eventExecutor")
    @EventListener
    public void onApplicationEvent(String icao) {
        try {
            logToFlightService.processLog(icao);
        } finally {
            busCoordinator.decrementLogCounter();
        }
    }
}
