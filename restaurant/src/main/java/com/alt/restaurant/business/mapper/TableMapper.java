package com.alt.restaurant.business.mapper;

import com.alt.restaurant.business.model.Table;
import com.alt.restaurant.datasource.model.TableEntity;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface TableMapper {

    Table mapToTable(TableEntity tableEntity);
    TableEntity mapToTableEntity(Table table);
    List<TableEntity> mapToTableEntity(List<Table> table);

}
