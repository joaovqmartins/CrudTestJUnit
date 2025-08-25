package br.com.infnet.service;

import br.com.infnet.model.User;
import br.com.infnet.repository.UserRepository;
import br.com.infnet.exception.InvalidUserException;

import java.util.List;

public class UserService {
    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public void registerUser(User user) {
        if (user.getName().length() < 3) {
            throw new InvalidUserException("Nome deve ter pelo menos 3 caracteres.");
        }
        repository.create(user);
    }

    public User getUser(int id) {
        return repository.read(id);
    }

    public List<User> listUsers() {
        return repository.findAll();
    }

    public void updateUser(User user) {
        repository.update(user);
    }

    public void removeUser(int id) {
        repository.delete(id);
    }
}

