package com.example.transcational_management.controller;


import com.example.transcational_management.entity.Address;
import com.example.transcational_management.entity.Employee;
import lombok.Data;

@Data
public class EmployeeRequest {
    private Employee employee;
    private Address address;
}
