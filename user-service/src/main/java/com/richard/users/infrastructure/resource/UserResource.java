package com.richard.users.infrastructure.resource;

import com.richard.users.domain.UserService;
import com.richard.users.infrastructure.persistence.entities.User;
import com.richard.users.infrastructure.resource.mapper.UserMapper;
import com.richard.users.infrastructure.resource.request.UserRequest;
import com.richard.users.infrastructure.resource.response.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/user")
public class UserResource {

    private final UserService service;
    private final UserMapper mapper;

    @PostMapping
    public ResponseEntity<Object> createUser(@RequestBody UserRequest request) {
        User created = service.createUser(mapper.requestToUser(request));
        return new ResponseEntity<>(mapper.userToUserResponse(created), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id) {

        Optional<User> userOptional = service.getUserById(id);

        return userOptional.map(user -> ResponseEntity.ok(mapper.userToUserResponse(user)))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateUser(@PathVariable Long id,
                                             @RequestBody UserRequest request) {
        service.updateUser(id, mapper.requestToUser(request));
        return ResponseEntity.ok("User updated successfully");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        try {
            service.deleteUser(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

}
