package com.alt.auth.api.mapper;

import com.alt.auth.api.model.UserDto;
import com.alt.auth.business.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserDtoMapper {

    User mapToUser(UserDto UserDto);
}
