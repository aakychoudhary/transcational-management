package com.example.transcational_management.service;


import com.example.transcational_management.entity.Address;
import com.example.transcational_management.entity.Employee;
import com.example.transcational_management.repository.EmployeeRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private AddressService addressService;


    @Transactional(rollbackOn = Exception.class)
    public void saveEmployeeAndAddress(Employee employee, Address address) {
        employeeRepository.save(employee);

        address.setEmpId(employee.getId());

        // for error/rollback
        if (address.getCity().equalsIgnoreCase("ErrorCity")) {
            throw new RuntimeException("Error in saveaddress");
        }

        addressService.saveAddress(address);
    }
}
