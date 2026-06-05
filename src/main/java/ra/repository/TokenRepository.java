package ra.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.entity.Employee;
import ra.entity.Token;
import java.util.List;
import java.util.Optional;

public interface TokenRepository
        extends JpaRepository<Token, Long> {
    Optional<Token> findByTokenValue(String tokenValue);

    List<Token> findAllByEmployeeAndExpiredFalseAndRevokedFalse(
            Employee employee);
}