package com.example.securitydemo.controller;

import com.example.securitydemo.entity.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class EmployeeController {

    @GetMapping("/employees")
    public List<Employee> getEmployees() {
        return Arrays.asList(
                new Employee(1L, "Nguyen Van A", 15000000),
                new Employee(2L, "Tran Thi B", 18000000),
                new Employee(3L, "Le Van C", 20000000)
        );
    }
}