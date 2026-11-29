
package ru.yandex.practicum.filmorate.controller;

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

    private final Map<Integer, Film> films = new HashMap<>();
    private int nextId = 1;

    @PostMapping
    public Film addFilm(@RequestBody Film film) {
        log.info("Получен запрос на создание фильма: {}", film);

        FilmValidator.validate(film);

        film.setId(nextId++);
        films.put(film.getId(), film);

        log.info("Фильм успешно создан: {}", film);

        return film;
    }

    @PutMapping
    public Film updateFilm(@RequestBody Film film) {
        log.info("Получен запрос на обновление фильма: {}", film);

        if (film.getId() == 0 || !films.containsKey(film.getId())) {
            log.warn("Попытка обновить несуществующий фильм: {}", film.getId());
            throw new NotFoundException("Фильм не найден");
        }

        FilmValidator.validate(film);

        films.put(film.getId(), film);

        log.info("Фильм успешно обновлён: {}", film);

        return film;
    }

    @GetMapping
    public Collection<Film> getAllFilms() {
        return films.values();
    }
}
