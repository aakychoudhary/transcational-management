package com.example.transcational_management.controller;


import com.example.transcational_management.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/save")
    public String saveData(@RequestBody EmployeeRequest request) {
        try {
            employeeService.saveEmployeeAndAddress(request.getEmployee(), request.getAddress());
            return "Employe and add are saved ";
        } catch (Exception e) {
            return "Transaction failed: " + e.getMessage();
        }
    }
}
