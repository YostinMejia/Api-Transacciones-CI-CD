package com.example.api_banco.user.integration;

import com.example.api_banco.exceptions.BaseExceptionResponse;
import com.example.api_banco.user.CreateUserDto;
import com.example.api_banco.user.User;
import com.example.api_banco.user.UserRepository;
import com.example.api_banco.user.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.postgresql.util.PSQLException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

import org.springframework.dao.DataIntegrityViolationException;
import org.testcontainers.junit.jupiter.Testcontainers;
import resources.TestContainersConfiguration;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;

@DataJpaTest
@Import({TestContainersConfiguration.class, UserService.class})
@Testcontainers
public class UserServiceIT {

    private static final Logger log = LoggerFactory.getLogger(UserServiceIT.class);
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserService userService;

    List<User> users;


    @BeforeEach
    void setUp() {
        User user1 = new User(new CreateUserDto(
                null,
                "100000001",
                "juan@example.com",
                "Juan Pérez",
                "+57",
                "3001112233",
                "Bogotá"
        ));

        User user2 = new User(new CreateUserDto(
                null,
                "100000002",
                "maria@example.com",
                "María López",
                "+57",
                "3012223344",
                "Medellín"
        ));


        users = List.of(user1, user2);

    }

    @Test
    void save_shouldRaiseDataIntegrityViolationException_whenUserIsRegisteredWithSameDniOrEmail() {
        //Arrange:
        User user = users.getFirst();

        // Act:
        userService.save(user);
        userRepository.flush();

        // Assert:
        Throwable throwable = assertThrows(DataIntegrityViolationException.class,
                () -> {
                    userService.save(user);
                    userRepository.flush();
                });


        assertEquals(DataIntegrityViolationException.class, throwable.getClass());

    }


    @Test
    void save_shouldCreateNewUser_whenUserIsNotRegistered() {
        //Arrange:
        User user = users.getFirst();

        // Act:
        User userSaved = userService.save(user);
        userRepository.flush();
        Optional<User> userRetrieved = userRepository.findByDniOrEmail(userSaved.getDni(), userSaved.getEmail());

        //Arrange:
        assertEquals(user, userSaved);
        assertTrue(userRetrieved.isPresent());
        assertEquals(user, userRetrieved.get());
    }


    @Test
    void findAll_shouldReturnUsers_whenExist() {
        //Arrange:
        userRepository.saveAllAndFlush(users);
        //Act:
        List<User> response = (List<User>) userService.findAll();
        //Assert:
        assertEquals(users.size(), response.size());
        assertTrue(users.contains(users.getFirst()));
        assertTrue(users.contains(users.getLast()));

    }

    @Test
    void findAll_shouldReturnEmptyList_whenNonExist() {

        //Act:
        List<User> response = (List<User>) userService.findAll();

        //Assert:
        assertEquals(0, response.size());
    }

    @Test
    void findById_shouldReturnOptionalUser_whenExist() {

        //Arrange:
        User user = users.getFirst();
        User userSaved = userRepository.save(user);
        userRepository.flush();
        //Act:
        Optional<User> response = userService.findById(userSaved.getId());
        //Arrange:
        assertTrue(response.isPresent());
        assertEquals(user, response.get());
    }

    @Test
    void findById_shouldReturnEmptyOptional_whenUserDoestNotExist() {

        //Arrange:
        Long nonExistId = 1L;
        //Act:
        Optional<User> response = userService.findById(nonExistId);
        //Arrange:
        assertFalse(response.isPresent());
    }


}
