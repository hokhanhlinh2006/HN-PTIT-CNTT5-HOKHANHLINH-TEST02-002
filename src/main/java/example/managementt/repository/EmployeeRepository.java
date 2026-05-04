package example.managementt.repository;

import com.example.employeemanagement.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface EmployeeRepository<Employee> extends JpaRepository<Employee, Long>,
        JpaSpecificationExecutor<Employee> {
}