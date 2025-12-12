package com.example.candidates.exception;

import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

class ApiExceptionHandlerTest {

    ApiExceptionHandler handler = new ApiExceptionHandler();

    @Test
    void testNotFound() {
        NotFoundException ex = new NotFoundException("Not found");
        ResponseEntity<?> resp = handler.handleNotFound(ex);
        assertEquals(404, resp.getStatusCode().value());
    }

    @Test
    void testBadRequest() {
        BadRequestException ex = new BadRequestException("Bad request");
        ResponseEntity<?> resp = handler.handleBadRequest(ex);
        assertEquals(422, resp.getStatusCode().value());
    }
}
