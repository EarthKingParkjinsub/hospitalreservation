package com.myportfolio.hospitalreservation.department.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/departments")
public class DepartmentsController {

    @GetMapping
    String all_departments() {
        return "내과,정형외과";
    }
}
