package pl.gatomek.flightradar.analyzer.adapter.out.log.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "log", schema = "radar_eventsaver")
public class LogEntity {

    // read-only entity
    @Id
    private Long id;

    @Column(name = "timestamp", nullable = false, updatable = false, columnDefinition = "timestamptz")
    private Instant timestamp;

    @Column(name = "icao", length = 16, nullable = false, updatable = false)
    private String icao;

    @Column(name = "flight", length = 32, updatable = false)
    private String flight;

    @Column(name = "latitude", precision = 9, scale = 6, updatable = false)
    private BigDecimal latitude;

    @Column(name = "longitude", precision = 9, scale = 6, updatable = false)
    private BigDecimal longitude;

    @Column(name = "alt_baro", length = 16, updatable = false)
    private String barometricAltitude;
}
