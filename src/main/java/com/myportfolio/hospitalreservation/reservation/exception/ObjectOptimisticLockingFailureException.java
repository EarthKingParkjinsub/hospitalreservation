package com.myportfolio.hospitalreservation.reservation.exception;

public class ObjectOptimisticLockingFailureException extends RuntimeException{
    public ObjectOptimisticLockingFailureException(){super("다른 요청이 먼저 처리되었습니다.");}
}
