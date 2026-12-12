package pl.gatomek.flightradar.analyzer.adapter.out.flightsummary.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@ToString
@Entity
@Table(name = "flightsummary", schema = "radar_eventsaver")
public class FlightSummaryEntity {
    @Id
    @Column(name = "uuid")
    private UUID uuid;

    @Column(name = "icao", length = 20, nullable = false)
    private String icao;

    @Column(name = "start", columnDefinition = "timestamptz")
    private Instant start;

    @Column(name = "stop", columnDefinition = "timestamptz")
    private Instant stop;

    @Column(name = "logsize")
    private Integer logSize;

    @Column(name = "duration")
    private Integer duration;

    @Column(name = "updated_at", columnDefinition = "timestamptz")
    private Instant updatedAt;
}
