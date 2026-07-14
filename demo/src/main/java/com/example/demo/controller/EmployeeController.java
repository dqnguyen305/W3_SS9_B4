package com.example.demo.controller;

import com.example.demo.dto.ApiResponse;
import com.example.demo.dto.EmployeeCreateDTO;
import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Employee>> createEmployee(
            @Valid @RequestBody EmployeeCreateDTO dto){

        Employee employee = employeeService.createEmployee(dto);

        ApiResponse<Employee> response =
                new ApiResponse<>(
                        "SUCCESS",
                        "Thêm nhân viên thành công",
                        employee
                );

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

}