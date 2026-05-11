package com.example.ex5.service;

import com.example.ex5.entity.Employee;
import com.example.ex5.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public Employee save(Employee employee) { return employeeRepository.save(employee); }
    public List<Employee> getAll() { return employeeRepository.findAll(); }
    public List<Employee> getByDepartment(String dept) { return employeeRepository.findByDepartment(dept); }
    public List<Employee> getByCity(String city) { return employeeRepository.findByCity(city); }
    public List<Employee> getBySalaryGreaterThan(Double salary) { return employeeRepository.findBySalaryGreaterThan(salary); }
    public List<Employee> getByNameContaining(String keyword) { return employeeRepository.findByNameContaining(keyword); }
    public List<Employee> getByDeptAndCity(String dept, String city) { return employeeRepository.findByDepartmentAndCity(dept, city); }
    public List<Employee> getBySalaryBetween(Double min, Double max) { return employeeRepository.findBySalaryBetween(min, max); }
    public List<Employee> getByDeptOrderedBySalary(String dept) { return employeeRepository.findByDepartmentOrderBySalaryDesc(dept); }
}