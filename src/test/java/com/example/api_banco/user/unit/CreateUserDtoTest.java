package com.example.api_banco.user.unit;

import com.example.api_banco.user.CreateUserDto;
import jakarta.validation.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Set;

class CreateUserDtoTest {

    Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory validatorFactory = Validation.buildDefaultValidatorFactory();
        validator = validatorFactory.getValidator();

    }

    @ParameterizedTest
    @CsvSource({
            ",9182312,juan@gmail.com,juan,57,30281238123,medellín, 0",
            "1,,,,,,, 7",
    })
    void whenCreateUserDtoIsInstantiated_thenReturnClass(Long id, String dni, String email, String name, String phonePrefix, String phoneNumber, String city, int expectedViolations) {
        //Arrange:
        CreateUserDto createUserDto = new CreateUserDto(id, dni, email, name, phonePrefix, phoneNumber, city);
        //Act:
        Set<ConstraintViolation<CreateUserDto>> violations = validator.validate(createUserDto);
        //Assert:
        assertEquals(expectedViolations, violations.size());

    }


}