package com.myportfolio.hospitalreservation.department.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class DepartmentsController {


    @GetMapping("/api/departments")
    @ResponseBody
    String all_departments(){
        return "내과,정형외과";

    }
}
