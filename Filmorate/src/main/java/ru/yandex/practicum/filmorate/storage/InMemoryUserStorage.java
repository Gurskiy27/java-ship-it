
package ru.yandex.practicum.filmorate.storage.user;

import org.springframework.stereotype.Component;
import ru.yandex.practicum.filmorate.exception.NotFoundException;
import ru.yandex.practicum.filmorate.model.User;

import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;

@Component
public class InMemoryUserStorage implements UserStorage {

    private final Map<Long, User> users = new LinkedHashMap<>();
    private long nextId = 1;

    @Override
    public User add(User user) {
        user.setId(nextId++);
        users.put(user.getId(), user);

        return user;
    }

    @Override
    public User update(User user) {
        if (user.getId() == null || !users.containsKey(user.getId())) {
            throw new NotFoundException(
                    "Пользователь с ID " + user.getId() + " не найден"
            );
        }

        User oldUser = users.get(user.getId());

        // Сохраняем друзей при обновлении пользователя.
        user.setFriends(new HashSet<>(oldUser.getFriends()));

        users.put(user.getId(), user);

        return user;
    }

    @Override
    public User getById(Long id) {
        User user = users.get(id);

        if (user == null) {
            throw new NotFoundException(
                    "Пользователь с ID " + id + " не найден"
            );
        }

        return user;
    }

    @Override
    public Collection<User> getAll() {
        return users.values();
    }

    @Override
    public void delete(Long id) {
        if (users.remove(id) == null) {
            throw new NotFoundException(
                    "Пользователь с ID " + id + " не найден"
            );
        }
    }
}
