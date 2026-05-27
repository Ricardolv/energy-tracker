package com.richard.users.infrastructure.resource.mapper;

import com.richard.users.infrastructure.persistence.entities.User;
import com.richard.users.infrastructure.resource.request.UserRequest;
import com.richard.users.infrastructure.resource.response.UserResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    User requestToUser(UserRequest userRequest);
    UserResponse userToUserResponse(User user);
}
