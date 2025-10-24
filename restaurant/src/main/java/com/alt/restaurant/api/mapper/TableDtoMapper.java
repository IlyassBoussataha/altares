package com.alt.restaurant.api.mapper;

import com.alt.restaurant.api.model.TableDto;
import com.alt.restaurant.business.model.Table;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface TableDtoMapper {

    Table mapToTable(TableDto tableDto);
    TableDto mapToTableDto(Table table);
}
