
package ru.yandex.practicum.filmorate.validation;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.filmorate.exception.ValidationException;
import ru.yandex.practicum.filmorate.model.Film;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FilmValidatorTest {

    @Test
    void shouldPassValidReleaseDate() {
        Film film = new Film();
        film.setReleaseDate(LocalDate.of(2000, 1, 1));

        assertDoesNotThrow(() -> FilmValidator.validate(film));
    }

    @Test
    void shouldRejectReleaseDateBeforeMinimum() {
        Film film = new Film();
        film.setReleaseDate(LocalDate.of(1895, 12, 27));

        assertThrows(ValidationException.class,
                () -> FilmValidator.validate(film));
    }
}
