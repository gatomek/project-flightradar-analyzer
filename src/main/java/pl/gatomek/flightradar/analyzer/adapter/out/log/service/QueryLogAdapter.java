package pl.gatomek.flightradar.analyzer.adapter.out.log.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pl.gatomek.flightradar.analyzer.adapter.out.log.mapper.FlightBorderLogMapper;
import pl.gatomek.flightradar.analyzer.adapter.out.log.mapper.LogEntityMapper;
import pl.gatomek.flightradar.analyzer.adapter.out.log.model.FlightBorderLogDto;
import pl.gatomek.flightradar.analyzer.adapter.out.log.model.LogEntity;
import pl.gatomek.flightradar.analyzer.adapter.out.log.repo.LogRepository;
import pl.gatomek.flightradar.analyzer.application.domain.model.FlightBorderLog;
import pl.gatomek.flightradar.analyzer.application.domain.model.Log;
import pl.gatomek.flightradar.analyzer.application.port.out.log.QueryLogPort;

import java.time.Instant;
import java.util.List;

@RequiredArgsConstructor
@Service
public class QueryLogAdapter implements QueryLogPort {

    private final LogRepository repository;

    @Override
    public List<Log> getLogs(String icao, Instant start) {
        List<LogEntity> logs = repository.getFlightLogsForIcao(icao, start);
        return LogEntityMapper.INSTANCE.toDomain(logs);
    }

    @Override
    public List<Log> getLogs(String icao, Instant start, Instant stop) {
        List<LogEntity> logs = repository.getFlightLogsForIcao(icao, start, stop);
        return LogEntityMapper.INSTANCE.toDomain(logs);
    }

    @Override
    public List<FlightBorderLog> getFlightBorderLogsForIcao(String icao) {
        List<FlightBorderLogDto> logs = repository.getFlightBorderLogsForIcao(icao);
        return FlightBorderLogMapper.INSTANCE.toDomain(logs);
    }

    @Override
    public List<FlightBorderLog> getFlightBorderLogsForIcao(String icao, Instant start) {
        List<FlightBorderLogDto> logs = repository.getFlightBorderLogsForIcao(icao, start);
        return FlightBorderLogMapper.INSTANCE.toDomain(logs);
    }
}
