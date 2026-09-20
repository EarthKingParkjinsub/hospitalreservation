package com.myportfolio.hospitalreservation.doctor.exception;

import com.myportfolio.hospitalreservation.department.exception.DepartmentNotFoundException;
import com.myportfolio.hospitalreservation.common.exception.ErrorResponseDTO;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class DoctorExceptionHandler {

    @ExceptionHandler(DoctorNotFoundException.class)
    public String handleDoctorNotFound(
            DoctorNotFoundException e,
            Model model,
            HttpServletResponse response
    ) {
        response.setStatus(HttpServletResponse.SC_NOT_FOUND);
        model.addAttribute("message", e.getMessage());

        return "error/404";
    }
    @ExceptionHandler(DoctorNotFoundApiException.class)
    public ResponseEntity<ErrorResponseDTO> handleDoctorNotFoundApi(
            DoctorNotFoundApiException e
    ) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponseDTO("fail", e.getMessage()));
    }


}