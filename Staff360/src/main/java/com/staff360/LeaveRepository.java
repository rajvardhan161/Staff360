package com.staff360;
import org.springframework.data.jpa.repository.*; import org.springframework.data.repository.query.Param; import jakarta.persistence.LockModeType; import java.util.*;
public interface LeaveRepository extends JpaRepository<LeaveRequest,Long> {
 @Lock(LockModeType.PESSIMISTIC_WRITE) @Query("select l from LeaveRequest l where l.id=:id") Optional<LeaveRequest> lock(@Param("id") Long id);
 @Query("select l.employeeId from LeaveRequest l where l.id=:id") Optional<Long> owner(@Param("id") Long id);
 List<LeaveRequest> findByEmployeeId(Long id);
}
