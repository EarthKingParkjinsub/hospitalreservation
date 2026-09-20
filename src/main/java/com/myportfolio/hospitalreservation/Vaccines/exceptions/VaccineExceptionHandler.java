package com.myportfolio.hospitalreservation.Vaccines.exceptions;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class VaccineExceptionHandler {

    @ExceptionHandler({OutOfVaccineStockException.class, AlreadyReservedVaccineException.class})
    public String handleVaccineConflict(
            RuntimeException e,
            Model model,
            HttpServletResponse response
    ) {
        response.setStatus(HttpServletResponse.SC_CONFLICT);
        model.addAttribute("message", e.getMessage());
        return "error/409";
    }

    @ExceptionHandler({VaccineReservationNotFoundException.class, VaccineScheduleNotFoundException.class})
    public String handleVaccineNotFound(
            RuntimeException e,
            Model model,
            HttpServletResponse response
    ) {
        response.setStatus(HttpServletResponse.SC_NOT_FOUND);
        model.addAttribute("message", e.getMessage());
        return "error/404";
    }

    @ExceptionHandler(UnauthorizedVaccineReservationAccessException.class)
    public String handleUnauthorizedVaccineReservation(
            UnauthorizedVaccineReservationAccessException e,
            Model model,
            HttpServletResponse response
    ) {
        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        model.addAttribute("message", e.getMessage());
        return "error/403";
    }

    @ExceptionHandler(AlreadyCancelledVaccineReservationException.class)
    public String handleAlreadyCancelledVaccineReservation(
            AlreadyCancelledVaccineReservationException e,
            Model model,
            HttpServletResponse response
    ) {
        response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        model.addAttribute("message", e.getMessage());
        return "error/400";
    }
}
