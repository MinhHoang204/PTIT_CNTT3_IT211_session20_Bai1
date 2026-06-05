package ra.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.entity.Employee;
import java.util.Optional;

public interface EmployeeRepository
        extends JpaRepository<Employee, Long> {
    Optional<Employee> findByUsername(String username);
}