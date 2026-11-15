package pl.gatomek.flightradar.analyzer.adapter.out.flight.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pl.gatomek.flightradar.analyzer.adapter.out.flight.entity.FlightEntity;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface FlightRepository extends JpaRepository<FlightEntity, Long> {
    Optional<FlightEntity> findFirstByIcaoOrderByStartDesc(String icao);
    Optional<FlightEntity> findByUuid(UUID uuid);
}
