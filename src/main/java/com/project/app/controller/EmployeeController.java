package com.project.app.controller;

import com.project.app.model.Employee;
import com.project.app.service.EmployeeService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public ResponseEntity<Page<Employee>> getEmployees(@PageableDefault(size = 10, sort = "id") Pageable pageable,
                                                       @RequestParam(required = false) String department) {
        if(department != null && !department.isBlank()) {
            return ResponseEntity.ok(employeeService.getEmployeesByDepartment(department, pageable));
        }
        return ResponseEntity.ok(employeeService.getAllEmployees(pageable));
    }
}