
package ru.yandex.practicum.filmorate.validation;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.filmorate.exception.ValidationException;
import ru.yandex.practicum.filmorate.model.User;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class UserValidatorTest {

    @Test
    void shouldPassValidUser() {
        User user = createUser();

        assertDoesNotThrow(() -> UserValidator.validate(user));
    }

    @Test
    void shouldRejectEmptyEmail() {
        User user = createUser();
        user.setEmail("");

        assertThrows(
                ValidationException.class,
                () -> UserValidator.validate(user)
        );
    }

    @Test
    void shouldRejectEmailWithoutAt() {
        User user = createUser();
        user.setEmail("testexample.com");

        assertThrows(
                ValidationException.class,
                () -> UserValidator.validate(user)
        );
    }

    @Test
    void shouldRejectEmptyLogin() {
        User user = createUser();
        user.setLogin("");

        assertThrows(
                ValidationException.class,
                () -> UserValidator.validate(user)
        );
    }

    @Test
    void shouldRejectLoginWithSpaces() {
        User user = createUser();
        user.setLogin("test user");

        assertThrows(
                ValidationException.class,
                () -> UserValidator.validate(user)
        );
    }

    @Test
    void shouldRejectFutureBirthday() {
        User user = createUser();
        user.setBirthday(LocalDate.now().plusDays(1));

        assertThrows(
                ValidationException.class,
                () -> UserValidator.validate(user)
        );
    }

    private User createUser() {
        User user = new User();
        user.setEmail("test@example.com");
        user.setLogin("testuser");
        user.setName("Test User");
        user.setBirthday(LocalDate.of(1995, 5, 15));
        return user;
    }
}
