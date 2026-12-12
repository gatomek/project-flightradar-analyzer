package pl.gatomek.flightradar.analyzer.adapter.out.flightsummary.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import pl.gatomek.flightradar.analyzer.adapter.out.flightsummary.model.FlightSummaryEntity;
import pl.gatomek.flightradar.analyzer.adapter.out.flightsummary.repo.FlightSummaryRepository;
import pl.gatomek.flightradar.analyzer.adapter.out.flightsummary.mapper.FlightSummaryMapper;
import pl.gatomek.flightradar.analyzer.application.domain.model.FlightSummary;
import pl.gatomek.flightradar.analyzer.application.port.out.flightsummary.CommandFlightSummaryPort;

import java.time.Instant;

@RequiredArgsConstructor
@Component
public class CommandFlightSummaryAdapter implements CommandFlightSummaryPort {

    private final FlightSummaryRepository repository;

    @Override
    public void save(FlightSummary summary) {
        FlightSummaryEntity e = FlightSummaryMapper.INSTANCE.toEntity(summary);
        e.setUpdatedAt(Instant.now());
        repository.save(e);
    }
}
