package br.pucminas_accmanager.accountmanager.exceptions.handlers.user;

import br.pucminas_accmanager.accountmanager.exceptions.ErrorResponseDTO;
import br.pucminas_accmanager.accountmanager.exceptions.types.EmailAlreadyExistsException;
import jakarta.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;
import static org.springframework.http.HttpStatus.CONFLICT;

class UserExceptionHandlerTest {

    private UserExceptionHandler handler;

    @Mock
    private HttpServletRequest request;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        handler = new UserExceptionHandler();
    }

    @Test
    void handlerSuccess() {

        String uri = "/api/v1/users";

        when(request.getRequestURI()).thenReturn(uri);

        EmailAlreadyExistsException ex = new EmailAlreadyExistsException("");

        ResponseEntity<ErrorResponseDTO> resp = handler.handleEmailExists(ex, request);

        ErrorResponseDTO body = resp.getBody();
        assertThat(body).isNotNull();
        assertThat(body.status()).isEqualTo(CONFLICT.value());
        assertThat(body.error()).isEqualTo(CONFLICT.getReasonPhrase());
        assertThat(body.path()).isEqualTo(uri);
        assertThat(body.timestamp()).isBeforeOrEqualTo(Instant.now());
    }
}
