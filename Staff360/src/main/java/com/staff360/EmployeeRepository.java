package com.staff360;
import org.springframework.data.jpa.repository.*; import org.springframework.data.repository.query.Param; import jakarta.persistence.LockModeType; import java.util.Optional;
public interface EmployeeRepository extends JpaRepository<Employee,Long> {
 @Lock(LockModeType.PESSIMISTIC_WRITE) @Query("select e from Employee e where e.id=:id") Optional<Employee> lock(@Param("id") Long id);
 boolean existsByEmailIgnoreCase(String email);
}
