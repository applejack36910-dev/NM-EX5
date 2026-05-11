package com.example.ex5.repository;

import com.example.ex5.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Find by department
    List<Employee> findByDepartment(String department);

    // Find by city
    List<Employee> findByCity(String city);

    // Find by salary greater than
    List<Employee> findBySalaryGreaterThan(Double salary);

    // Find by salary less than
    List<Employee> findBySalaryLessThan(Double salary);

    // Find by name containing (like search)
    List<Employee> findByNameContaining(String keyword);

    // Find by department and city
    List<Employee> findByDepartmentAndCity(String department, String city);

    // Find by salary between
    List<Employee> findBySalaryBetween(Double min, Double max);

    // Order by salary descending
    List<Employee> findByDepartmentOrderBySalaryDesc(String department);
}