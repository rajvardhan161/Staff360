package com.staff360;
import jakarta.persistence.*;
@Entity public class Employee {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 public String name; @Column(unique=true,nullable=false) public String email;
 public String department; public String designation; public boolean active=true;
 public int leaveBalance=20;
}
