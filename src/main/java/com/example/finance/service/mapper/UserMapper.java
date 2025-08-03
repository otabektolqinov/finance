package com.example.finance.service.mapper;

import com.example.finance.dto.UserRequestDto;
import com.example.finance.dto.UserResponseDto;
import com.example.finance.model.Users;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    Users toEntity(UserRequestDto dto);

    UserResponseDto toDto(Users users);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Users updateFields(@MappingTarget Users users, UserRequestDto dto);
}
