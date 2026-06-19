package com.spaces.spaces.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.Collections;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler exceptionHandler = new GlobalExceptionHandler();

    @Test
    void debeManejarErroresValidacion() {
        MethodArgumentNotValidException mockException = mock(MethodArgumentNotValidException.class);
        BindingResult mockBindingResult = mock(BindingResult.class);
        FieldError fieldError = new FieldError("objeto", "nombre", "El nombre es requerido");

        when(mockException.getBindingResult()).thenReturn(mockBindingResult);
        when(mockBindingResult.getFieldErrors()).thenReturn(Collections.singletonList(fieldError));

        Map<String, String> respuesta = exceptionHandler.manejoErroresValidacion(mockException);

        assertNotNull(respuesta);
        assertEquals(1, respuesta.size());
        assertEquals("El nombre es requerido", respuesta.get("nombre"));
    }

    @Test
    void debeManejarErroresNegocioConMensaje() {
        RuntimeException ex = new RuntimeException("Error de negocio personalizado");
        Map<String, String> respuesta = exceptionHandler.manejoErroresNegocio(ex);

        assertNotNull(respuesta);
        assertEquals("Error de negocio personalizado", respuesta.get("error"));
    }

    @Test
    void debeManejarErroresNegocioConMensajeNulo() {
        RuntimeException ex = new RuntimeException((String) null);
        Map<String, String> respuesta = exceptionHandler.manejoErroresNegocio(ex);

        assertNotNull(respuesta);
        assertEquals(null, respuesta.get("error"));
    }
}