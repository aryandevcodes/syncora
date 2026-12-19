package com.syncora.common.exception;

import com.syncora.common.response.ApiResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

class GlobalExceptionHandlerTest {

    private GlobalExceptionHandler handler;

    @BeforeEach
    void setUp() {
        handler = new GlobalExceptionHandler();
    }

    @Test
    void apiExceptionReturnsBadRequestEnvelope() {
        ResponseEntity<ApiResponse<String>> response =
                handler.handleApi(new ApiException("Invalid request"));

        assertEquals(400, response.getStatusCode().value());
        assertNotNull(response.getBody());
        assertFalse(response.getBody().isSuccess());
        assertEquals("Invalid request", response.getBody().getMessage());
        assertNull(response.getBody().getData());
    }

    @Test
    void resourceNotFoundReturnsNotFoundEnvelope() {
        ResponseEntity<ApiResponse<String>> response =
                handler.handleResourceNotFound(new ResourceNotFoundException("Room not found"));

        assertEquals(404, response.getStatusCode().value());
        assertNotNull(response.getBody());
        assertFalse(response.getBody().isSuccess());
        assertEquals("Room not found", response.getBody().getMessage());
        assertNull(response.getBody().getData());
    }

    @Test
    void unexpectedExceptionReturnsServerErrorEnvelope() {
        ResponseEntity<ApiResponse<String>> response =
                handler.handleOther(new IllegalStateException("Unexpected failure"));

        assertEquals(500, response.getStatusCode().value());
        assertNotNull(response.getBody());
        assertFalse(response.getBody().isSuccess());
        assertEquals("Unexpected error: Unexpected failure", response.getBody().getMessage());
        assertNull(response.getBody().getData());
    }
}
