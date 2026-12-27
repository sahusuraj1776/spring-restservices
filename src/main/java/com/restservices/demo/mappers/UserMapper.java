package com.restservices.demo.mappers;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import com.restservices.demo.dtos.UserMsDto;
import com.restservices.demo.entities.User;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    // User to UserMsDto
    @Mapping(source = "email",target = "emailAddress")
    UserMsDto userToUserMsDto(User user);

    // List<User> to List<UserMsSto>
    List<UserMsDto> usersToUserDtos(List<User> users);
}
