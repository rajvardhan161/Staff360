package com.staff360;
import jakarta.persistence.*; import java.time.LocalDate;
@Entity public class LeaveRequest {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 public Long employeeId; public LocalDate startDate; public LocalDate endDate; public String reason;
 @Enumerated(EnumType.STRING) public Status status=Status.PENDING;
 public enum Status {PENDING,APPROVED,REJECTED}
}
