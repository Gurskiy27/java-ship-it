
package ru.yandex.practicum.filmorate.storage.film;

import org.springframework.stereotype.Component;
import ru.yandex.practicum.filmorate.exception.NotFoundException;
import ru.yandex.practicum.filmorate.model.Film;

import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;

@Component
public class InMemoryFilmStorage implements FilmStorage {

    private final Map<Long, Film> films = new LinkedHashMap<>();
    private long nextId = 1;

    @Override
    public Film add(Film film) {
        film.setId(nextId++);
        films.put(film.getId(), film);

        return film;
    }

    @Override
    public Film update(Film film) {
        if (film.getId() == null || !films.containsKey(film.getId())) {
            throw new NotFoundException(
                    "Фильм с ID " + film.getId() + " не найден"
            );
        }

        Film oldFilm = films.get(film.getId());

        // Сохраняем лайки при обновлении фильма.
        film.setLikes(new HashSet<>(oldFilm.getLikes()));

        films.put(film.getId(), film);

        return film;
    }

    @Override
    public Film getById(Long id) {
        Film film = films.get(id);

        if (film == null) {
            throw new NotFoundException(
                    "Фильм с ID " + id + " не найден"
            );
        }

        return film;
    }

    @Override
    public Collection<Film> getAll() {
        return films.values();
    }

    @Override
    public void delete(Long id) {
        if (films.remove(id) == null) {
            throw new NotFoundException(
                    "Фильм с ID " + id + " не найден"
            );
        }
    }
}
