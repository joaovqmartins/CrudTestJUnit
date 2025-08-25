package br.com.infnet.service;

import br.com.infnet.model.User;
import br.com.infnet.repository.UserRepository;
import net.jqwik.api.*;

import static org.junit.jupiter.api.Assertions.*;

class UserServicePropertyTest {

    @Property
    void shouldRegisterUsersWithValidNameAndEmail(
            @ForAll("validNames") String name,
            @ForAll("validEmails") String email) {

        UserRepository repo = new UserRepository();
        UserService service = new UserService(repo);
        User user = new User(1, name, email);

        service.registerUser(user);

        assertEquals(user, service.getUser(1));
    }

    @Provide
    Arbitrary<String> validNames() {
        return Arbitraries.strings()
                .withCharRange('a', 'z')
                .ofMinLength(3).ofMaxLength(10);
    }

    @Provide
    Arbitrary<String> validEmails() {
        return Arbitraries.strings()
                .withCharRange('a', 'z')
                .ofMinLength(3).ofMaxLength(5)
                .map(s -> s + "@mail.com");
    }
}
