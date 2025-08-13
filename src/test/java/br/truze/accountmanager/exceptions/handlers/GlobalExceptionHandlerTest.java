package br.pucminas_accmanager.accountmanager.exceptions.handlers;

import br.pucminas_accmanager.accountmanager.exceptions.ErrorResponseDTO;
import jakarta.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;
import static org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR;

class GlobalExceptionHandlerTest {

    private GlobalExceptionHandler handler;

    @Mock
    private HttpServletRequest request;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        handler = new GlobalExceptionHandler();
    }

    @Test
    void handlerSuccess() {

        String uri = "/api/v1/test";

        when(request.getRequestURI()).thenReturn(uri);

        Exception ex = new RuntimeException("Erro");

        ResponseEntity<ErrorResponseDTO> resp = handler.handleAllUncaught(ex, request);

        ErrorResponseDTO body = resp.getBody();

        assertThat(body).isNotNull();
        assertThat(body.status()).isEqualTo(INTERNAL_SERVER_ERROR.value());
        assertThat(body.error()).isEqualTo(INTERNAL_SERVER_ERROR.getReasonPhrase());
        assertThat(body.path()).isEqualTo(uri);
        assertThat(body.timestamp()).isBeforeOrEqualTo(Instant.now());
    }
}
