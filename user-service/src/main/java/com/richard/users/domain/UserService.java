package com.richard.users.domain;

import com.richard.users.application.exceptions.UserAlreadyExistsException;
import com.richard.users.application.exceptions.UserNotFoundException;
import com.richard.users.infrastructure.persistence.entities.User;
import com.richard.users.infrastructure.persistence.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import static org.apache.commons.lang3.StringUtils.isNotBlank;


@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;

    public User create(User user) {

        if (repository.existsByEmail(user.getEmail())) {
            throw new UserAlreadyExistsException("E-mail exists: " + user.getEmail());
        }
        return repository.save(user);
    }

    public User getById(final Long id) {
        return findById(id);
    }

    public void update(final Long id, final User user) {
        User userBase = findById(id);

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

    public void delete(final Long id) {
        User userBase = findById(id);
        repository.delete(userBase);
    }

    private User findById(final Long id) throws UserNotFoundException {
        return repository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id {}" + id));
    }
}
