package com.example.demo.ms_etudiant.exception;

import com.example.demo.ms_etudiant.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EtudiantNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleClientNotFound(
            EtudiantNotFoundException ex
    ) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(ex.getMessage()));
    }
}
