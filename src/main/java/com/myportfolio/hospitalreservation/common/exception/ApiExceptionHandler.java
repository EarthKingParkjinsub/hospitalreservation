package com.myportfolio.hospitalreservation.common.exception;

import com.myportfolio.hospitalreservation.department.exception.DepartmentNotFoundException;
import com.myportfolio.hospitalreservation.doctor.exception.DoctorNotFoundApiException;
import com.myportfolio.hospitalreservation.doctor.exception.DoctorNotFoundException;
import com.myportfolio.hospitalreservation.member.exception.DuplicateUsernameException;
import com.myportfolio.hospitalreservation.member.exception.PasswordMismatchException;
import com.myportfolio.hospitalreservation.reservation.admin.exception.InvalidReservationStatusException;
import com.myportfolio.hospitalreservation.reservation.exception.AlreadyCancelledReservationException;
import com.myportfolio.hospitalreservation.reservation.exception.DoctorUnavailableException;
import com.myportfolio.hospitalreservation.reservation.exception.DuplicateReservationException;
import com.myportfolio.hospitalreservation.reservation.exception.InvalidReservationScheduleException;
import com.myportfolio.hospitalreservation.reservation.exception.InvalidReservationTimeException;
import com.myportfolio.hospitalreservation.reservation.exception.LoginRequiredException;
import com.myportfolio.hospitalreservation.reservation.exception.ObjectOptimisticLockingFailureException;
import com.myportfolio.hospitalreservation.reservation.exception.ReservationNotFoundException;
import com.myportfolio.hospitalreservation.reservation.exception.UnauthorizedReservationAccessException;
import com.myportfolio.hospitalreservation.vaccine.exception.AlreadyCancelledVaccineReservationException;
import com.myportfolio.hospitalreservation.vaccine.exception.AlreadyReservedVaccineException;
import com.myportfolio.hospitalreservation.vaccine.exception.OutOfVaccineStockException;
import com.myportfolio.hospitalreservation.vaccine.exception.UnauthorizedVaccineReservationAccessException;
import com.myportfolio.hospitalreservation.vaccine.exception.VaccineReservationNotFoundException;
import com.myportfolio.hospitalreservation.vaccine.schedule.exception.InvalidVaccineReservationStatusException;
import com.myportfolio.hospitalreservation.vaccine.schedule.exception.InvalidVaccineScheduleException;
import com.myportfolio.hospitalreservation.vaccine.schedule.exception.VaccineCancellationDeadlineException;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestControllerAdvice(annotations = RestController.class)
@Order(Ordered.HIGHEST_PRECEDENCE)
public class ApiExceptionHandler {

    @ExceptionHandler({
            DepartmentNotFoundException.class,
            DoctorNotFoundException.class,
            DoctorNotFoundApiException.class,
            ReservationNotFoundException.class,
            VaccineReservationNotFoundException.class,
            com.myportfolio.hospitalreservation.vaccine.exception.VaccineScheduleNotFoundException.class,
            com.myportfolio.hospitalreservation.vaccine.schedule.exception.VaccineScheduleNotFoundException.class
    })
    public ResponseEntity<ErrorResponseDTO> handleNotFound(RuntimeException e) {
        return error(HttpStatus.NOT_FOUND, e.getMessage());
    }

    @ExceptionHandler({
            UnauthorizedReservationAccessException.class,
            UnauthorizedVaccineReservationAccessException.class
    })
    public ResponseEntity<ErrorResponseDTO> handleForbidden(RuntimeException e) {
        return error(HttpStatus.FORBIDDEN, e.getMessage());
    }

    @ExceptionHandler(LoginRequiredException.class)
    public ResponseEntity<ErrorResponseDTO> handleUnauthorized(RuntimeException e) {
        return error(HttpStatus.UNAUTHORIZED, e.getMessage());
    }

    @ExceptionHandler({
            DuplicateUsernameException.class,
            DuplicateReservationException.class,
            DoctorUnavailableException.class,
            AlreadyCancelledReservationException.class,
            AlreadyReservedVaccineException.class,
            AlreadyCancelledVaccineReservationException.class,
            OutOfVaccineStockException.class,
            ObjectOptimisticLockingFailureException.class,
            InvalidReservationStatusException.class,
            InvalidVaccineReservationStatusException.class,
            VaccineCancellationDeadlineException.class,
            IllegalStateException.class
    })
    public ResponseEntity<ErrorResponseDTO> handleConflict(RuntimeException e) {
        return error(HttpStatus.CONFLICT, e.getMessage());
    }

    @ExceptionHandler({
            PasswordMismatchException.class,
            InvalidReservationScheduleException.class,
            InvalidReservationTimeException.class,
            InvalidVaccineScheduleException.class,
            IllegalArgumentException.class,
            HttpMessageNotReadableException.class,
            MissingServletRequestParameterException.class,
            MethodArgumentTypeMismatchException.class
    })
    public ResponseEntity<ErrorResponseDTO> handleBadRequest(Exception e) {
        String message = e.getMessage();
        if (e instanceof HttpMessageNotReadableException) {
            message = "요청 본문의 형식이 올바르지 않습니다.";
        } else if (e instanceof MissingServletRequestParameterException) {
            message = "필수 요청 파라미터가 누락되었습니다.";
        } else if (e instanceof MethodArgumentTypeMismatchException) {
            message = "요청 파라미터의 형식이 올바르지 않습니다.";
        }
        return error(HttpStatus.BAD_REQUEST, message);
    }

    private ResponseEntity<ErrorResponseDTO> error(HttpStatus status, String message) {
        return ResponseEntity
                .status(status)
                .body(new ErrorResponseDTO("fail", message));
    }
}
