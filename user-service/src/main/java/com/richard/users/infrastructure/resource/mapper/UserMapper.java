package com.richard.users.infrastructure.resource.mapper;

import com.richard.users.infrastructure.persistence.entities.User;
import com.richard.users.infrastructure.resource.request.CreateUserRequest;
import com.richard.users.infrastructure.resource.request.UpdateUserRequest;
import com.richard.users.infrastructure.resource.response.UserResponse;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    User createRequestToUser(CreateUserRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    User updateRequestToUser(UpdateUserRequest userRequest);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    UserResponse userToUserResponse(User user);
}
