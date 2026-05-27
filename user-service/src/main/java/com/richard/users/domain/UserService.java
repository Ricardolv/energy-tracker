package com.richard.users.domain;

import com.richard.users.application.exceptions.UserAlreadyExistsException;
import com.richard.users.application.exceptions.UserNotFoundException;
import com.richard.users.infrastructure.persistence.entities.User;
import com.richard.users.infrastructure.persistence.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

import static org.apache.commons.lang3.StringUtils.isNotBlank;


@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;

    public User createUser(User user) {

        if (repository.existsByEmail(user.getEmail())) {
            throw new UserAlreadyExistsException("E-mail já cadastrado: " + user.getEmail());
        }

        return repository.save(user);
    }

    public Optional<User> getUserById(Long id) {
        return repository.findById(id);
    }

    public void updateUser(Long id, User user) {

        User userBase = repository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User nao encontrado"));


        if (isNotBlank(user.getName())) {
            userBase.setName(user.getName());
        }

        if (isNotBlank(user.getSurname())) {
            userBase.setSurname(user.getSurname());
        }

        if (isNotBlank(userBase.getEmail())) {
            userBase.setEmail(userBase.getEmail());
        }

        if (isNotBlank(userBase.getAddress())) {
            userBase.setAddress(userBase.getAddress());
        }

        userBase.setAlerting(user.isAlerting());
        userBase.setEnergyAlertingThreshold(user.getEnergyAlertingThreshold());

        repository.save(userBase);
    }

    public void deleteUser(Long id) {

        User userBase = repository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User nao encontrado"));

        repository.delete(userBase);
    }
}
