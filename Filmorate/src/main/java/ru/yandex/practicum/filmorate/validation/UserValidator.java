
package ru.yandex.practicum.filmorate.validation;

import lombok.extern.slf4j.Slf4j;
import ru.yandex.practicum.filmorate.exception.ValidationException;
import ru.yandex.practicum.filmorate.model.User;

import java.time.LocalDate;

@Slf4j
public class UserValidator {

    public static void validate(User user) {
        if (user == null) {
            throw new ValidationException("Пользователь не может быть пустым");
        }

        if (user.getEmail() == null
                || user.getEmail().isBlank()
                || !user.getEmail().contains("@")) {
            log.warn("Ошибка валидации: неправильный email");
            throw new ValidationException(
                    "Email не может быть пустым и должен содержать @"
            );
        }

        if (user.getLogin() == null
                || user.getLogin().isBlank()
                || user.getLogin().contains(" ")) {
            log.warn("Ошибка валидации: неправильный login");
            throw new ValidationException(
                    "Логин не может быть пустым и содержать пробелы"
            );
        }

        if (user.getBirthday() == null
                || user.getBirthday().isAfter(LocalDate.now())) {
            log.warn("Ошибка валидации: неправильная дата рождения");
            throw new ValidationException(
                    "Дата рождения не может быть в будущем"
            );
        }
    }
}
