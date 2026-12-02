
package ru.yandex.practicum.filmorate.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.yandex.practicum.filmorate.exception.ValidationException;
import ru.yandex.practicum.filmorate.model.Film;
import ru.yandex.practicum.filmorate.storage.film.FilmStorage;
import ru.yandex.practicum.filmorate.storage.user.UserStorage;
import ru.yandex.practicum.filmorate.validation.FilmValidator;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
public class FilmService {

    private final FilmStorage filmStorage;
    private final UserStorage userStorage;

    public FilmService(FilmStorage filmStorage, UserStorage userStorage) {
        this.filmStorage = filmStorage;
        this.userStorage = userStorage;
    }

    public Film addFilm(Film film) {
        FilmValidator.validate(film);

        log.info("Добавление фильма: {}", film.getName());

        return filmStorage.add(film);
    }

    public Film updateFilm(Film film) {
        FilmValidator.validate(film);

        log.info("Обновление фильма с ID {}", film.getId());

        return filmStorage.update(film);
    }

    public Film getFilm(Long id) {
        return filmStorage.getById(id);
    }

    public Collection<Film> getAllFilms() {
        return filmStorage.getAll();
    }

    public Film addLike(Long filmId, Long userId) {
        Film film = filmStorage.getById(filmId);

        // Проверяем, что пользователь существует.
        userStorage.getById(userId);

        // Set не позволяет одному пользователю поставить два лайка.
        film.getLikes().add(userId);

        log.info(
                "Пользователь {} поставил лайк фильму {}",
                userId,
                filmId
        );

        return film;
    }

    public Film removeLike(Long filmId, Long userId) {
        Film film = filmStorage.getById(filmId);

        userStorage.getById(userId);

        film.getLikes().remove(userId);

        log.info(
                "Пользователь {} удалил лайк у фильма {}",
                userId,
                filmId
        );

        return film;
    }

    public List<Film> getPopularFilms(Integer count) {
        int resultCount = count == null ? 10 : count;

        if (resultCount < 1) {
            throw new ValidationException(
                    "Параметр count должен быть больше 0"
            );
        }

        return filmStorage.getAll().stream()
                .sorted(
                        Comparator.comparingInt(
                                        (Film film) -> film.getLikes().size()
                                ).reversed()
                                .thenComparing(Film::getId)
                )
                .limit(resultCount)
                .collect(Collectors.toList());
    }
}
