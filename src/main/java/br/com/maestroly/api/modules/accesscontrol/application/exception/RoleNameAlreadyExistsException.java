package br.com.maestroly.api.modules.accesscontrol.application.exception;

public class RoleNameAlreadyExistsException extends RuntimeException {
    public RoleNameAlreadyExistsException(String name) {
        super("Já existe uma role com o nome: " + name);
    }
}
