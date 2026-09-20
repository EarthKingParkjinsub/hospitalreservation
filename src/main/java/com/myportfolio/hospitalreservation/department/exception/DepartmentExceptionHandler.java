package com.myportfolio.hospitalreservation.department.exception;

import com.myportfolio.hospitalreservation.common.exception.ErrorResponseDTO;
import com.myportfolio.hospitalreservation.common.exception.ErrorResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class DepartmentExceptionHandler {

    @ExceptionHandler(DepartmentNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleDepartmentNotFound(
            DepartmentNotFoundException e
    ) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponseDTO("fail", e.getMessage()));
    }
}