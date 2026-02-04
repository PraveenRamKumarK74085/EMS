package com.example.employee.service;

import com.example.employee.entity.Employee;
import com.example.employee.exception.RecordNotFoundException;
import com.example.employee.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    @Autowired
    public EmployeeService(EmployeeRepository employeeRepository){
        this.employeeRepository = employeeRepository;
    }

    public Employee addEmployee(Employee employee){
        return employeeRepository.save(employee);
    }

    public List<Employee> getEmployees(){
        return employeeRepository.findAll();
    }

    public Employee getEmployeeById(Integer empId){
        return employeeRepository.findById(empId).orElseThrow(() ->
                new RecordNotFoundException("Employee record not found with Id: " + empId));
    }

    public Employee updateEmployeeById(Integer empId, Employee employee){
        Employee data = employeeRepository.findById(empId).orElseThrow(() ->
                new RecordNotFoundException("Employee record not found with Id: " + empId));
        data.setName(employee.getName());
        data.setEmailId(employee.getEmailId());
        data.setMobileNumber(employee.getMobileNumber());
        data.setLocation(employee.getLocation());
        return employeeRepository.save(data);
    }

    public void deleteEmployeeById(Integer empId){
        employeeRepository.deleteById(empId);
    }
}
