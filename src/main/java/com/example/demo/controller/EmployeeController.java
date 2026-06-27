package com.example.demo.controller;

import com.example.demo.service.EmployeeService;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Employee;


@RestController
@RequestMapping("/employees") // Creates common mapping , the we can specific post, get like alone
public class EmployeeController {

    private final EmployeeService employeeService;

    //Constructor Injection
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    //CREATE/SAVE
    //@RequestBody - Converts the incoming JSON into an Employee object.
    @PostMapping
    public Employee saveEmployee(@RequestBody Employee emp){
        return employeeService.saveEmployee(emp);
    }

    //READ/GET
    @GetMapping
    public List<Employee> getAllEmployee(){
        return employeeService.getAllEmployess();
    }

    //READ by ID
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Long id){
        return employeeService.getEmployeeById(id);
    }
    
    //UPDATE Department by ID
    @PutMapping("/{id}")
    public Employee updateEmployeeDepartment(@PathVariable Long id){
            return employeeService.updateEmployeeDepartment(id);
    }

    //DELETE by Id

    @DeleteMapping("/{id}")
    public String deleteEmployeeById(@PathVariable Long id){
        employeeService.deleteEmployeeById(id);
        return "Employee Deleted Successfully";
    }
    

}
