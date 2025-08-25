package br.com.infnet.repository;

import br.com.infnet.model.User;
import br.com.infnet.exception.UserNotFoundException;

import java.util.*;

public class UserRepository {
    private final Map<Integer, User> storage = new HashMap<>();

    public void create(User user) {
        storage.put(user.getId(), user);
    }

    public User read(int id) {
        return Optional.ofNullable(storage.get(id))
                .orElseThrow(() -> new UserNotFoundException(id));
    }

    public void update(User user) {
        if (!storage.containsKey(user.getId())) {
            throw new UserNotFoundException(user.getId());
        }
        storage.put(user.getId(), user);
    }

    public void delete(int id) {
        if (storage.remove(id) == null) {
            throw new UserNotFoundException(id);
        }
    }

    public List<User> findAll() {
        return List.copyOf(storage.values());
    }
}
