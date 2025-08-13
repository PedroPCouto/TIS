package br.pucminas_accmanager.accountmanager.exceptions.types;

public class UserNotFound extends RuntimeException {
    public UserNotFound(String message) {
        super(message);
    }
}
