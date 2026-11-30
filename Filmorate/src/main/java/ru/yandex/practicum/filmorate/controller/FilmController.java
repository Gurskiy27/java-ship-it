package ru.yandex.practicum.filmorate.controller;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import ru.yandex.practicum.filmorate.exception.NotFoundException;
import ru.yandex.practicum.filmorate.model.Film;
import ru.yandex.practicum.filmorate.validation.FilmValidator;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/films")
public class FilmController {

    private final Map<Long, Film> films = new HashMap<>();

    private long nextId = 1;

    @PostMapping
    public Film addFilm(@Valid @RequestBody Film film) {

        log.info("Получен запрос на создание фильма: {}", film);

        FilmValidator.validate(film);

        film.setId(nextId++);

        films.put(film.getId(), film);

        log.info("Фильм успешно создан: {}", film);

        return film;
    }

    @PutMapping
    public Film updateFilm(@Valid @RequestBody Film film) {

        log.info("Получен запрос на обновление фильма: {}", film);

        if (film.getId() == null || !films.containsKey(film.getId())) {

            log.warn("Фильм с ID {} не найден", film.getId());

            throw new NotFoundException(
                    "Фильм с ID " + film.getId() + " не найден"
            );
        }

        FilmValidator.validate(film);

        films.put(film.getId(), film);

        log.info("Фильм успешно обновлён: {}", film);

        return film;
    }

    @GetMapping
    public Collection<Film> getAllFilms() {

        log.info("Получен запрос на получение всех фильмов");

        return films.values();
    }
}