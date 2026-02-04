package com.example.employee.controller;

import com.example.employee.entity.Employee;
import com.example.employee.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {

    private final EmployeeService employeeService;

    @Autowired
    public EmployeeController(EmployeeService employeeService){
        this.employeeService = employeeService;
    }

    @PostMapping
    public ResponseEntity<Employee> employee(@RequestBody @Valid Employee employee){
        return new ResponseEntity<>(employeeService.addEmployee(employee), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Employee>> employee(){
        return new ResponseEntity<>(employeeService.getEmployees(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployee(@PathVariable(name = "id") Integer empId){
        return  new ResponseEntity<>(employeeService.getEmployeeById(empId), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> employee(@PathVariable(name="id") Integer empId, @RequestBody Employee employee){
        return new ResponseEntity<>(employeeService.updateEmployeeById(empId,employee),HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> employee(@PathVariable Integer id){
        employeeService.deleteEmployeeById(id);
        return new ResponseEntity<>("Deleted successfully",HttpStatus.OK);
    }
}
