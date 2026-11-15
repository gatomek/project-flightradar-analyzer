# project-flightradar-analyzer
Project Flightradar - Flight Analyzer

## Links
* https://www.baeldung.com/java-mapstruct-null-values-handling

```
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
                from radar_eventsaver.event e
                where e.icao = :icao and e.timestamp >= NOW() - make_interval(days => :days)
            )
            select 
                log.id,
                log.icao,
                log.flight,
                log.timestamp,
                log.prev_timestamp as prevTimestamp,
                log.delta
            from logs_with_delta log
            where delta is null or delta > 1800
            order by log.timestamp 
            """,
            nativeQuery = true
    )
```


```
with logs (id, icao, timestamp, flight, prev_timestamp, delta) 
as (
  select 
  id,
  icao, 
  timestamp, 
  flight,
  LAG(timestamp) over (order by e.timestamp ) as prev_timestamp,
  extract( epoch from( timestamp - LAG(timestamp) over (order by e.timestamp ))) as delta
  from radar_eventsaver.event e
  where e.icao = 'a03f48'
  order by e.timestamp

)

select * from logs
where (delta is null or delta > 30*60) or (timestamp = (select max(timestamp) from logs))
```
```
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
                from radar_eventsaver.event e
                where e.icao = :icao and e.timestamp >= NOW() - make_interval(days => :days)
            )
            select 
                log.id,
                log.icao,
                log.flight,
                log.timestamp,
                log.prev_timestamp as prevTimestamp,
                log.delta
            from logs_with_delta log
            where (delta is null or delta > 1800) or (timestamp = (select max(timestamp) from logs_with_delta))
            order by log.timestamp 
            """,
            nativeQuery = true
    )
    // @formatter:on
    List<FlightBorderLogDto> getFlightBorderLogsForIcao(@Param("icao") String icao, @Param("days") int days);

```