package br.com.maestroly.api.modules.accesscontrol.application.exception;

public class PermissionNotFoundException extends RuntimeException {
    public PermissionNotFoundException(String slug) {
        super("Não encontrado Permissão com o slug: " + slug);
    }
}
