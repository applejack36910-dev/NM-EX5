package com.example.ex5.controller;

import com.example.ex5.entity.Employee;
import com.example.ex5.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping
    public Employee addEmployee(@RequestBody Employee employee) {
        return employeeService.save(employee);
    }

    @GetMapping
    public List<Employee> getAll() { return employeeService.getAll(); }

    @GetMapping("/department/{dept}")
    public List<Employee> getByDept(@PathVariable String dept) {
        return employeeService.getByDepartment(dept);
    }

    @GetMapping("/city/{city}")
    public List<Employee> getByCity(@PathVariable String city) {
        return employeeService.getByCity(city);
    }

    @GetMapping("/salary/greater/{salary}")
    public List<Employee> getSalaryGreater(@PathVariable Double salary) {
        return employeeService.getBySalaryGreaterThan(salary);
    }

    @GetMapping("/search/{keyword}")
    public List<Employee> search(@PathVariable String keyword) {
        return employeeService.getByNameContaining(keyword);
    }

    @GetMapping("/filter")
    public List<Employee> filter(@RequestParam String dept, @RequestParam String city) {
        return employeeService.getByDeptAndCity(dept, city);
    }

    @GetMapping("/salary/between")
    public List<Employee> between(@RequestParam Double min, @RequestParam Double max) {
        return employeeService.getBySalaryBetween(min, max);
    }

    @GetMapping("/department/{dept}/sorted")
    public List<Employee> sorted(@PathVariable String dept) {
        return employeeService.getByDeptOrderedBySalary(dept);
    }

    //MethodURLDescriptionPOST/employeesAdd employeeGET/employeesGet allGET/employees/department/{dept}By departmentGET/employees/city/{city}By cityGET/employees/salary/greater/{salary}Salary > valueGET/employees/search/{keyword}Name contains keywordGET/employees/filter?dept=IT&city=ChennaiDept + CityGET/employees/salary/between?min=30000&max=70000Salary betweenGET/employees/department/{dept}/sortedBy dept, sorted salary DESC
}