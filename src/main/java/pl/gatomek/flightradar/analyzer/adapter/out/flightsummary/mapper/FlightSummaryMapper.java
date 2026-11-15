package pl.gatomek.flightradar.analyzer.adapter.out.flightsummary.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import pl.gatomek.flightradar.analyzer.adapter.out.flightsummary.model.FlightSummaryEntity;
import pl.gatomek.flightradar.analyzer.application.domain.model.FlightSummary;

@Mapper
public interface FlightSummaryMapper {

    FlightSummaryMapper INSTANCE = Mappers.getMapper(FlightSummaryMapper.class);

    FlightSummaryEntity toEntity(FlightSummary e);
}
