package br.pucminas_accmanager.accountmanager.exceptions.types;

public class ClientNotFoundException extends RuntimeException {
    public ClientNotFoundException(String client) {
        super("Cliente não encontrado na base de dados: " + client);
    }
}
