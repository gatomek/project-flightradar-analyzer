package pl.gatomek.flightradar.analyzer.adapter.out.flight.flightadapter;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pl.gatomek.flightradar.analyzer.adapter.out.flight.entity.FlightEntity;
import pl.gatomek.flightradar.analyzer.adapter.out.flight.mapper.FlightMapper;
import pl.gatomek.flightradar.analyzer.adapter.out.flight.repository.FlightRepository;
import pl.gatomek.flightradar.analyzer.application.domain.model.Flight;
import pl.gatomek.flightradar.analyzer.application.port.out.flight.CommandFlightPort;
import pl.gatomek.flightradar.analyzer.application.port.out.flight.QueryFlightPort;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class CommandFlightAdapter implements CommandFlightPort, QueryFlightPort {

    private final FlightRepository flightRepository;

    @Override
    public void saveAll(List<Flight> flights) {
        List<FlightEntity> fes = FlightMapper.INSTANCE.toEntity(flights);
        flightRepository.saveAll(fes);
    }

    @Override
    public Flight getCurrentFlightForIcao(String icao) {
        Optional<FlightEntity> fe = flightRepository.findFirstByIcaoAndStopIsNullOrderByStartDesc(icao);
        return fe.map(FlightMapper.INSTANCE::toDomain).orElse(null);
    }

    @Override
    public Flight getByUuid(UUID uuid) {
        Optional<FlightEntity> fe = flightRepository.findByUuid(uuid);
        return fe.map(FlightMapper.INSTANCE::toDomain).orElse(null);
    }

    @Override
    public List<Flight> getCurrentFlights()
    {
        List<FlightEntity> fe = flightRepository.findFlightEntitiesByStopIsNull();
        return FlightMapper.INSTANCE.toDomain(fe);
    }
}
