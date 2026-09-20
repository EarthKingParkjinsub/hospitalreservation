package com.myportfolio.hospitalreservation.Reservations.exceptions;

public class ObjectOptimisticLockingFailureException extends RuntimeException{
    public ObjectOptimisticLockingFailureException(){super("다른 요청이 먼저 처리되었습니다.");}
}
