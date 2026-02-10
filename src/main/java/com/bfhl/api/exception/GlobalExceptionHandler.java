package com.bfhl.api.exception;

import com.bfhl.api.dto.BfhlResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @Value("${official.email}")
    private String officialEmail;

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<BfhlResponse> handleIllegalArgument(IllegalArgumentException ex) {
        BfhlResponse response = new BfhlResponse(false, officialEmail, ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<BfhlResponse> handleGenericException(Exception ex) {
        BfhlResponse response = new BfhlResponse(false, officialEmail, "Internal server error");
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}
