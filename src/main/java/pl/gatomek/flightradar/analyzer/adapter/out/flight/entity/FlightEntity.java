package pl.gatomek.flightradar.analyzer.adapter.out.flight.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "flight", schema = "radar_eventsaver")
public class FlightEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "flight_seq")
    @SequenceGenerator(name = "flight_seq", sequenceName = "flight_id_seq", allocationSize = 1, schema = "radar_eventsaver")
    private Long id;

    @Column(name = "uuid")
    private UUID uuid;

    @Column(name = "icao", length = 20, nullable = false)
    private String icao;

    @Column(name = "flight", length = 20)
    private String flight;

    @Column(name = "start", columnDefinition = "timestamptz")
    private Instant start;

    @Column(name = "stop", columnDefinition = "timestamptz")
    private Instant stop;
}
