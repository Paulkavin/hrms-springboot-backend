package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;
import com.example.demo.repository.EmployeeRepository;
import com.example.demo.entity.Employee;

@Service
public class EmployeeService {

   private final EmployeeRepository employeeRepository;

   public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    /* Other way - Older
    @Autowired
    private EmployeeRepository repo;
    */

    //1. Save Method, return saved employee object 
    //Query will be created by hibernate
    public Employee saveEmployee(Employee emp){
        return employeeRepository.save(emp);
    }

    //2. Get All Method, return list of employees
    public List<Employee> getAllEmployess(){
        return employeeRepository.findAll();
    }
    
    //3. GET by ID Method, return employee object
    //findById() - return Optional<Employee> object, so we need to use get() or orElse(null)
    public Employee getEmployeeById(Long id){
        // return employeeRepository.findById(id).get(); //get() - return the object, orElse(null) - return null if not found
        return employeeRepository.findById(id).orElseThrow(()-> new RuntimeException("Employee not found with id: " + id)); //orElseThrow() - throw exception if not found
    }
    
    //4. UPDATE  Department

    public Employee updateEmployeeDepartment(Long id){
        Employee emp= employeeRepository.findById(id).orElseThrow(()-> new RuntimeException("Not Found"));
        if (emp!=null) {
            emp.setDepartment("HR");
            employeeRepository.save(emp);

        } 

        return emp;
    }

    //5 DELETE 

    public void deleteEmployeeById(Long id){
        Employee emp = employeeRepository.findById(id).orElseThrow(()-> new RuntimeException("Not Found"));
        // employeeRepository.deleteById(id);
        employeeRepository.delete(emp);
    }

    }
