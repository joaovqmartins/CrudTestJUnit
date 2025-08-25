package br.com.infnet.exception;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(int id) {
        super("Usuário com ID " + id + " não encontrado.");
    }
}
