package com.myportfolio.hospitalreservation.reservation.exception;

import com.myportfolio.hospitalreservation.common.exception.ErrorResponseDTO;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.Map;

@ControllerAdvice
public class ReservationExceptionHandler {

    @ExceptionHandler(DoctorUnavailableException.class)
    public ResponseEntity<ErrorResponseDTO> handleDoctorUnavailableException(
            DoctorUnavailableException e
    ) {
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(new ErrorResponseDTO("fail", e.getMessage()));
    }

    @ExceptionHandler(ObjectOptimisticLockingFailureException.class)
    public String handleOptimisticLockException(
            ObjectOptimisticLockingFailureException e,
            Model model,
            HttpServletResponse response
    ) {
        response.setStatus(HttpServletResponse.SC_CONFLICT);
        model.addAttribute("message", "다른 요청이 먼저 처리되었습니다. 다시 확인해주세요.");
        return "error/409";
    }

    @ExceptionHandler(DuplicateReservationException.class)
    public ResponseEntity<ErrorResponseDTO> handleDuplicateReservation(DuplicateReservationException e) {
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(new ErrorResponseDTO("fail", e.getMessage()));
    }

    @ExceptionHandler(ReservationNotFoundException.class)
    public String handleReservationNotFound(
            ReservationNotFoundException e,
            Model model,
            HttpServletResponse response
    ) {
        response.setStatus(HttpServletResponse.SC_NOT_FOUND);

        model.addAttribute("message", e.getMessage());
        return "error/404";
    }

    @ExceptionHandler(UnauthorizedReservationAccessException.class)
    public String handleUnauthorizedReservationAccess(
            UnauthorizedReservationAccessException e,
            Model model,
            HttpServletResponse response
    ) {
        response.setStatus(HttpServletResponse.SC_FORBIDDEN);

        model.addAttribute("message", e.getMessage());
        return "error/403";
    }

    @ExceptionHandler(LoginRequiredException.class)
    public ResponseEntity<ErrorResponseDTO> handleLoginRequired(LoginRequiredException e) {
        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(new ErrorResponseDTO("fail", e.getMessage()));
    }

    @ExceptionHandler(AlreadyCancelledReservationException.class)
    public String handleAlreadyCancelledReservation(
            AlreadyCancelledReservationException e,
            Model model,
            HttpServletResponse response
    ) {
        response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        model.addAttribute("message", e.getMessage());
        return "error/400";
    }
}