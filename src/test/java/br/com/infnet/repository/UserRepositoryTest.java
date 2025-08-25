package br.com.infnet.repository;

import br.com.infnet.model.User;
import br.com.infnet.exception.UserNotFoundException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserRepositoryTest {

    @Test
    void shouldCreateAndReadUser() {
        UserRepository repo = new UserRepository();
        User user = new User(1, "João", "joao@email");
        repo.create(user);

        assertEquals(user, repo.read(1));
    }

    @Test
    void shouldThrowWhenUserNotFound() {
        UserRepository repo = new UserRepository();
        assertThrows(UserNotFoundException.class, () -> repo.read(99));
    }
}
