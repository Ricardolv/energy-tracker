package com.richard.users.infrastructure.resource;

import com.richard.users.domain.UserService;
import com.richard.users.infrastructure.persistence.entities.User;
import com.richard.users.infrastructure.resource.mapper.UserMapper;
import com.richard.users.infrastructure.resource.request.CreateUserRequest;
import com.richard.users.infrastructure.resource.request.UpdateUserRequest;
import com.richard.users.infrastructure.resource.response.UserResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@Validated
@RequestMapping("/api/v1/user")
public class UserResource {

    private final UserService service;
    private final UserMapper mapper;

    @PostMapping
    public ResponseEntity<Object> createUser(@Valid @RequestBody CreateUserRequest request) {
        User created = service.create(mapper.createRequestToUser(request));
        return new ResponseEntity<>(mapper.userToUserResponse(created), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(mapper.userToUserResponse(service.getById(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateUser(@PathVariable Long id,
                                             @RequestBody UpdateUserRequest request) {
        service.update(id, mapper.updateRequestToUser(request));
        return ResponseEntity.ok("User updated successfully");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

}
