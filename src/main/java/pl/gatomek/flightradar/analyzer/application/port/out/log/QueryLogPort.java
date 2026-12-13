package pl.gatomek.flightradar.analyzer.application.port.out.log;

import pl.gatomek.flightradar.analyzer.application.domain.model.FlightBorderLog;
import pl.gatomek.flightradar.analyzer.application.domain.model.Log;

import java.time.Instant;
import java.util.List;

public interface QueryLogPort {
    List<Log> getLogs(String icao, Instant start);

    Log getLastLog(String icao, Instant start);

    List<Log> getLogs(String icao, Instant start, Instant stop);

    List<FlightBorderLog> getFlightBorderLogsForIcao(String icao);

    List<FlightBorderLog> getFlightBorderLogsForIcao(String icao, Instant start);
}
