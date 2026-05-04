package example.managementt.repository;

import com.example.employeemanagement.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository<Department> extends JpaRepository<Department, Long> {
}