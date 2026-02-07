package com.santos.spring_postgresql.mapper;

import com.santos.spring_postgresql.dto.UserDTO;
import com.santos.spring_postgresql.entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper {

    UserEntity toUserEntity(UserDTO userDTO);
}
