package pl.gatomek.flightradar.analyzer.adapter.out.log.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pl.gatomek.flightradar.analyzer.adapter.out.log.model.FlightBorderLogDto;
import pl.gatomek.flightradar.analyzer.adapter.out.log.model.LogEntity;

import java.time.Instant;
import java.util.List;

@Repository
public interface LogRepository extends JpaRepository<LogEntity, Long> {

    // @formatter:off
    @Query( """
        select log from LogEntity log
        where log.icao = :icao and log.timestamp >= :start
        order by log.timestamp"""
    )
     // @formatter:on
    List<LogEntity> getFlightLogsForIcao(
            @Param("icao") String icao,
            @Param("start") Instant start
    );

    // @formatter:off
    @Query( """
        select log from LogEntity log
        where log.icao = :icao and log.timestamp >= :start
        order by log.timestamp desc
        limit 1"""
    )
    // @formatter:on
    LogEntity getFlightLastLogForIcao(
            @Param("icao") String icao,
            @Param("start") Instant start
    );

    // @formatter:off
    @Query( """
        select log from LogEntity log
        where log.icao = :icao and log.timestamp >= :start and log.timestamp <= :stop
        order by log.timestamp"""
    )
    // @formatter:on
    List<LogEntity> getFlightLogsForIcao(
            @Param("icao") String icao,
            @Param("start") Instant start,
            @Param("stop") Instant stop
    );

    // @formatter:off
    @Query(
            value = """
            with logs_with_delta as
            (
                select
                    id,
                    icao,
                    timestamp,
                    flight,
                    LAG(timestamp,1) over (order by e.timestamp ) as prev_timestamp,
                    extract( epoch from( timestamp - LAG(timestamp) over (order by e.timestamp ))) as delta
                from radar_eventsaver.log e
                where e.icao = :icao
            )
            select
                log.id,
                log.icao,
                log.flight,
                log.timestamp,
                log.prev_timestamp as prevTimestamp,
                log.delta
            from logs_with_delta log
            where (delta is null or delta > 1800)
            order by log.timestamp""",
            nativeQuery = true
    )
    // @formatter:on
    List<FlightBorderLogDto> getFlightBorderLogsForIcao(@Param("icao") String icao);

    // @formatter:off
    @Query(
            value = """
            with logs_with_delta as
            (
                select
                    id,
                    icao,
                    timestamp,
                    flight,
                    LAG(timestamp,1) over (order by e.timestamp ) as prev_timestamp,
                    extract( epoch from( timestamp - LAG(timestamp) over (order by e.timestamp ))) as delta
                from radar_eventsaver.log e
                where e.icao = :icao and e.timestamp >= :start
            )
            select
                log.id,
                log.icao,
                log.flight,
                log.timestamp,
                log.prev_timestamp as prevTimestamp,
                log.delta
            from logs_with_delta log
            where (delta is null or delta > 1800)
            order by log.timestamp""",
            nativeQuery = true
    )
    // @formatter:on
    List<FlightBorderLogDto> getFlightBorderLogsForIcao(@Param("icao") String icao, @Param("start") Instant start);
}
