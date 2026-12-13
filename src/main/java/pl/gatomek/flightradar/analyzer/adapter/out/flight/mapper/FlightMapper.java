package pl.gatomek.flightradar.analyzer.adapter.out.flight.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import pl.gatomek.flightradar.analyzer.adapter.out.flight.entity.FlightEntity;
import pl.gatomek.flightradar.analyzer.application.domain.model.Flight;

import java.util.List;

@Mapper
public interface FlightMapper {

    FlightMapper INSTANCE = Mappers.getMapper(FlightMapper.class);

    Flight toDomain(FlightEntity fe);
    List<Flight> toDomain(List<FlightEntity> fe);
    FlightEntity toEntity(Flight e);
    List<FlightEntity> toEntity(List<Flight> e);
}
