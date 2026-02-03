package br.com.maestroly.api.modules.accesscontrol.web.handler;

import br.com.maestroly.api.modules.accesscontrol.application.exception.PermissionNotFoundException;
import br.com.maestroly.api.modules.accesscontrol.application.exception.RoleNameAlreadyExistsException;
import br.com.maestroly.api.modules.accesscontrol.web.dto.StandardError;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice(basePackages = "br.com.maestroly.api.modules.accesscontrol.web.controller")
public class AccessControlExceptionHandler {

    @ExceptionHandler(RoleNameAlreadyExistsException.class)
    public ResponseEntity<StandardError> handle(RoleNameAlreadyExistsException ex, HttpServletRequest request) {
        var status = HttpStatus.CONFLICT;
        var body = new StandardError(
                Instant.now(),
                status.value(),
                status.getReasonPhrase(),
                ex.getMessage(),
                request.getRequestURI()
        );
        return ResponseEntity.status(status).body(body);
    }

    @ExceptionHandler(PermissionNotFoundException.class)
    public ResponseEntity<StandardError> handle(PermissionNotFoundException ex, HttpServletRequest request) {
        var status = HttpStatus.NOT_FOUND;
        var body = new StandardError(
                Instant.now(),
                status.value(),
                status.getReasonPhrase(),
                ex.getMessage(),
                request.getRequestURI()
        );
        return ResponseEntity.status(status).body(body);
    }
}
