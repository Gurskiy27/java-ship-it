package ru.yandex.practicum.filmorate.controller;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import ru.yandex.practicum.filmorate.exception.NotFoundException;
import ru.yandex.practicum.filmorate.model.User;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/users")
public class UserController {

    private final Map<Long, User> users = new HashMap<>();

    private long nextId = 1;

    @PostMapping
    public User addUser(@Valid @RequestBody User user) {

        log.info("Получен запрос на создание пользователя: {}", user);

        if (user.getName() == null || user.getName().isBlank()) {
            user.setName(user.getLogin());
        }

        user.setId(nextId++);

        users.put(user.getId(), user);

        log.info("Пользователь успешно создан: {}", user);

        return user;
    }

    @PutMapping
    public User updateUser(@Valid @RequestBody User user) {

        log.info("Получен запрос на обновление пользователя: {}", user);

        if (user.getId() == null || !users.containsKey(user.getId())) {

            log.warn("Пользователь с ID {} не найден", user.getId());

            throw new NotFoundException(
                    "Пользователь с ID " + user.getId() + " не найден"
            );
        }

        if (user.getName() == null || user.getName().isBlank()) {
            user.setName(user.getLogin());
        }

        users.put(user.getId(), user);

        log.info("Пользователь успешно обновлён: {}", user);

        return user;
    }

    @GetMapping
    public Collection<User> getAllUsers() {

        log.info("Получен запрос на получение всех пользователей");

        return users.values();
    }
}