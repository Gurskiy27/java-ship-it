
package ru.yandex.practicum.filmorate.validation;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.filmorate.exception.ValidationException;
import ru.yandex.practicum.filmorate.model.Film;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class FilmValidatorTest {

    @Test
    void shouldPassValidFilm() {
        Film film = new Film();
        film.setName("The Green Mile");
        film.setDescription("Drama");
        film.setReleaseDate(LocalDate.of(1999, 12, 6));
        film.setDuration(189);

        assertDoesNotThrow(() -> FilmValidator.validate(film));
    }

    @Test
    void shouldRejectEmptyName() {
        Film film = createFilm();
        film.setName("");

        assertThrows(
                ValidationException.class,
                () -> FilmValidator.validate(film)
        );
    }

    @Test
    void shouldRejectLongDescription() {
        Film film = createFilm();
        film.setDescription("a".repeat(201));

        assertThrows(
                ValidationException.class,
                () -> FilmValidator.validate(film)
        );
    }

    @Test
    void shouldRejectOldReleaseDate() {
        Film film = createFilm();
        film.setReleaseDate(LocalDate.of(1895, 12, 27));

        assertThrows(
                ValidationException.class,
                () -> FilmValidator.validate(film)
        );
    }

    @Test
    void shouldRejectZeroDuration() {
        Film film = createFilm();
        film.setDuration(0);

        assertThrows(
                ValidationException.class,
                () -> FilmValidator.validate(film)
        );
    }

    private Film createFilm() {
        Film film = new Film();
        film.setName("Test Film");
        film.setDescription("Test description");
        film.setReleaseDate(LocalDate.of(2000, 1, 1));
        film.setDuration(120);
        return film;
    }
}
