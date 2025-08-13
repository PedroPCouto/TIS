package br.pucminas_accmanager.accountmanager.exceptions.handlers.client;

import br.pucminas_accmanager.accountmanager.controllers.ClientController;
import br.pucminas_accmanager.accountmanager.controllers.UserController;
import br.pucminas_accmanager.accountmanager.exceptions.ErrorResponseDTO;
import br.pucminas_accmanager.accountmanager.exceptions.types.ClientNotFoundException;
import br.pucminas_accmanager.accountmanager.exceptions.types.EmailAlreadyExistsException;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice(assignableTypes = ClientController.class)
@Order(Ordered.HIGHEST_PRECEDENCE)
public class ClientExceptionHandler {

    private final Logger LOG = LoggerFactory.getLogger(this.getClass());

    @ExceptionHandler(ClientNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleClientNotFound(
            EmailAlreadyExistsException ex,
            HttpServletRequest request
    ) {

        ErrorResponseDTO body = new ErrorResponseDTO(
                Instant.now(),
                HttpStatus.CONFLICT.value(),
                HttpStatus.CONFLICT.getReasonPhrase(),
                ex.getMessage(),
                request.getRequestURI()
        );

        LOG.error(ex.getMessage());

        return ResponseEntity.status(HttpStatus.CONFLICT).body(body);
    }
}
