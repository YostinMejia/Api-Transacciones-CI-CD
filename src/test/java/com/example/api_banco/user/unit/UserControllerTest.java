package com.example.api_banco.user.unit;

import com.example.api_banco.exceptions.BadRequestHandler;
import com.example.api_banco.user.CreateUserDto;
import com.example.api_banco.user.User;
import com.example.api_banco.user.UserController;
import com.example.api_banco.user.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@Import(BadRequestHandler.class)
@WebMvcTest(UserController.class)
class UserControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private UserService userService;

    List<User> users;
    CreateUserDto createUserDto;

    @BeforeEach
    void setUp() {
        createUserDto = new CreateUserDto(
                null,
                "100000001",
                "juan@example.com",
                "Juan Pérez",
                "+57",
                "3001112233",
                "Bogotá"
        );
        User user1 = new User(createUserDto);

        User user2 = new User(new CreateUserDto(
                null,
                "100000002",
                "maria@example.com",
                "María López",
                "+57",
                "3012223344",
                "Medellín"
        ));

        User user3 = new User(new CreateUserDto(
                null,
                "100000003",
                "carlos@example.com",
                "Carlos Ramírez",
                "+57",
                "3023334455",
                "Cali"
        ));

        User user4 = new User(new CreateUserDto(
                null,
                "100000004",
                "juan.dup@example.com",
                "Juan Dup",
                "+57",
                "3034445566",
                "Bogotá"
        ));


        users = List.of(user1, user2, user3, user4);

    }

    @Test
    void findAll_shouldReturnUserList_whenUsersExist() throws Exception {
        //Arrange:
        when(userService.findAll()).thenReturn(users);

        //Act:
        mockMvc.perform(get("/api/v1/users")).andDo(print())
//                Assert:
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.size()").value(4))
                .andExpect(jsonPath("$[0].name").value(users.getFirst().getName()))
        ;

//        Mockito.verify(userService, Mockito.times(1))

    }

    @Test
    void findAll_shouldReturnEmptyList_whenUsersDoesNotExist() throws Exception {
        //Arrange:
        when(userService.findAll()).thenReturn(List.of());

        //Act
        mockMvc.perform(get("/api/v1/users")).andDo(print())
                //Assert:
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.size()").value(0))
        ;

        Mockito.verify(userService, Mockito.times(1)).findAll();

    }

    @Test
    void findById_shouldReturnOptionalUser_whenUserExist() throws Exception {
        //Arrange:
        Long id = 1L;
        User user = users.getFirst();


        when(userService.findById(id)).thenReturn(Optional.of(user));

        //Act:
        mockMvc.perform(get("/api/v1/users/" + id)).andDo(print())
//                Assert:
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.dni").value(user.getDni()))
                .andExpect(jsonPath("$.email").value(user.getEmail()))
                .andExpect(jsonPath("$.name").value(user.getName()))
                .andExpect(jsonPath("$.phonePrefix").value(user.getPhonePrefix()))
                .andExpect(jsonPath("$.phoneNumber").value(user.getPhoneNumber()))
                .andExpect(jsonPath("$.city").value(user.getCity()))
        ;

//        Mockito.verify(userService, Mockito.times(1))

    }

    @Test
    void findById_shouldReturnEmptyOption_whenUserDoesNotExist() throws Exception {
        //Arrange:
        Long nonExistingId = 1L;
        when(userService.findById(nonExistingId)).thenReturn(Optional.empty());

        //Act:
        mockMvc.perform(get("/api/v1/users/{id}", nonExistingId)).andDo(print())
//        Assert:
                .andExpect(status().isNotFound())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(content().string("null"));

//        Mockito.verify(userService, Mockito.times(1))


    }


    @Test
    void save_shouldReturnUserCreated_whenUserDoesNotExist() throws Exception {
        //Arrange:
        User user = users.getFirst();
        when(userService.save(user)).thenReturn(user);

        //Act
        mockMvc.perform(post("/api/v1/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createUserDto))).andDo(print())
//                Assert:
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.dni").value(user.getDni()))
                .andExpect(jsonPath("$.email").value(user.getEmail()))
                .andExpect(jsonPath("$.name").value(user.getName()))
                .andExpect(jsonPath("$.phonePrefix").value(user.getPhonePrefix()))
                .andExpect(jsonPath("$.phoneNumber").value(user.getPhoneNumber()))
                .andExpect(jsonPath("$.city").value(user.getCity()));

//        Mockito.verify(userService, Mockito.times(1))


    }

    @Test
    void save_shouldReturnExceptionFormated_whenUserExist() throws Exception {
        //Arrange:
        User user = users.getFirst();

        String duplicateKeyMessage = "ERROR: llave duplicada viola restricción de unicidad «user_dni_key»\n  Detail: Ya existe la llave (dni)=(%s).";
        DataIntegrityViolationException duplicateKeyException = new DataIntegrityViolationException(String.format(duplicateKeyMessage, createUserDto.dni()));

        when(userService.save(user)).thenThrow(duplicateKeyException);

        //Act:
        mockMvc.perform(post("/api/v1/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createUserDto))).andDo(print())
                // Assert:
                .andExpect(status().isBadRequest())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.statusCode").value(HttpStatus.BAD_REQUEST.value()))
                .andExpect(jsonPath("$.date").exists())
                .andExpect(jsonPath("$.message[0]").value(String.format(duplicateKeyMessage, createUserDto.dni())))
        ;

//        Mockito.verify(userService, Mockito.times(1))


    }


}