package com.myportfolio.hospitalreservation.Departments.exceptions;

public class DepartmentNotFoundException extends RuntimeException {

    public DepartmentNotFoundException() {
        super("진료과 정보를 찾을 수 없습니다.");
    }
}