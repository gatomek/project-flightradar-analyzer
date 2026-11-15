package pl.gatomek.flightradar.analyzer.adapter.out.log.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import pl.gatomek.flightradar.analyzer.adapter.out.log.model.FlightBorderLogDto;
import pl.gatomek.flightradar.analyzer.application.domain.model.FlightBorderLog;

import java.util.List;

@Mapper
public interface FlightBorderLogMapper {
    FlightBorderLogMapper INSTANCE = Mappers.getMapper(FlightBorderLogMapper.class);

    List<FlightBorderLog> toDomain(List<FlightBorderLogDto> flightBorderLogDto);
    FlightBorderLog toDomain(FlightBorderLogDto flightBorderLogDto);
}
