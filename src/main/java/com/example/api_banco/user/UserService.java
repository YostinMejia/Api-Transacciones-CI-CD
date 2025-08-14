package com.example.api_banco.user;

import org.postgresql.util.PSQLException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Iterable<User> findAll() {
        return userRepository.findAll();
    }

    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }

    private Optional<User> findByDniOrEmail(String dni, String email) {return userRepository.findByDniOrEmail(dni, email);}

    public User save(User user) throws DataIntegrityViolationException {
        Optional<User> userSearch = findByDniOrEmail(user.getDni(), user.getEmail());
        if (userSearch.isPresent()) {
            throw new DataIntegrityViolationException("The user is already registered");
        }
        return userRepository.save(user);
    }

}
