package pl.gatomek.flightradar.analyzer.adapter.in.currentFlight.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;
import pl.gatomek.flightradar.analyzer.adapter.in.currentFlight.model.FlightPositionDto;
import pl.gatomek.flightradar.analyzer.adapter.in.currentFlight.model.FlightReportDto;
import pl.gatomek.flightradar.analyzer.application.domain.model.FlightPosition;
import pl.gatomek.flightradar.analyzer.application.domain.model.FlightReport;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Mapper
public interface FlightDetailsDtoMapper {

    FlightDetailsDtoMapper INSTANCE = Mappers.getMapper(FlightDetailsDtoMapper.class);

    @Mapping(target = "start", source = "start", qualifiedByName = "truncateToSeconds")
    FlightReportDto toDto(FlightReport report);

    @Mapping(target = "timestamp", source = "timestamp", qualifiedByName = "truncateToSeconds")
    FlightPositionDto toDto(FlightPosition flightPosition);

    @Named("truncateToSeconds")
    default Instant truncateToSeconds(Instant instant) {
        return instant == null ? null : instant.truncatedTo(ChronoUnit.SECONDS);
    }
}
