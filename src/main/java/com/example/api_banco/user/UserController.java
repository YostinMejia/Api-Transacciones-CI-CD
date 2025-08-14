package com.example.api_banco.user;

import jakarta.validation.Valid;
import org.postgresql.util.PSQLException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping(path = "api/v1/users")
public class UserController {
    @Autowired
    private final UserService userService;

    UserController(UserService userService) {
        this.userService = userService;
    }


    @GetMapping
    Iterable<User> findAll() {
        return userService.findAll();
    }

    @GetMapping("/{id}")
    ResponseEntity<Optional<User>> findById(@PathVariable Long id) {
        Optional<User> user = userService.findById(id);
        if (user.isPresent()) {
            return new ResponseEntity<>(user, HttpStatus.OK);
        }
        return new ResponseEntity<>(user, HttpStatus.NOT_FOUND);
    }

    @PostMapping
    ResponseEntity<User> save(@Valid @RequestBody CreateUserDto userDto) {
        return new ResponseEntity<>(userService.save(new User(userDto)), HttpStatus.CREATED);
    }

}
