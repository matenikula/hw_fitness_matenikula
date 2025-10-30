package hu.nitrowise.hwfitness.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import hu.nitrowise.hwfitness.dto.DailyActivityDto;
import hu.nitrowise.hwfitness.model.DailyActivity;

/**
 * Mapper for converting between {@link DailyActivity} entities and DTOs.
 */
@Mapper(componentModel = "spring")
public interface DailyActivityMapper {

    DailyActivityDto toDto(DailyActivity entity);

    @Mapping(target = "id", ignore = true)
    DailyActivity toEntity(DailyActivityDto dto);

    List<DailyActivityDto> toDtoList(List<DailyActivity> entityList);

    List<DailyActivity> toEntityList(List<DailyActivityDto> dtoList);
}
