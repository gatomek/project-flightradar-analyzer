package pl.gatomek.flightradar.analyzer.adapter.in.currentFlight.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.gatomek.flightradar.analyzer.adapter.in.currentFlight.mapper.FlightDetailsDtoMapper;
import pl.gatomek.flightradar.analyzer.adapter.in.currentFlight.model.FlightReportDto;
import pl.gatomek.flightradar.analyzer.application.domain.model.FlightReport;
import pl.gatomek.flightradar.analyzer.application.port.in.CurrentFlightReportUseCase;

@RequiredArgsConstructor
@RestController
@RequestMapping("/current-flight")
public class CurrentFlightController {

    private final CurrentFlightReportUseCase currentFlightReportUseCase;

    @GetMapping("/{icao}")
    public FlightReportDto getCurrentFlightReport(@PathVariable("icao") String icao) {
        FlightReport flightReport = currentFlightReportUseCase.getFlightReport(icao);
        return FlightDetailsDtoMapper.INSTANCE.toDto(flightReport);
    }
}
