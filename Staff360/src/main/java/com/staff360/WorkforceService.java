package com.staff360;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import org.springframework.web.server.ResponseStatusException; import org.springframework.http.HttpStatus; import java.time.*; import java.time.temporal.ChronoUnit;
@Service public class WorkforceService {
 private final EmployeeRepository employees; private final LeaveRepository leaves;
 public WorkforceService(EmployeeRepository employees,LeaveRepository leaves){this.employees=employees;this.leaves=leaves;}
 static ResponseStatusException bad(String msg){return new ResponseStatusException(HttpStatus.BAD_REQUEST,msg);}
 static ResponseStatusException missing(){return new ResponseStatusException(HttpStatus.NOT_FOUND,"Record not found");}
 @Transactional public Employee create(String name,String email,String department,String designation){
 if(employees.existsByEmailIgnoreCase(email)) throw bad("Email already exists");
 Employee e=new Employee(); e.name=name.trim();e.email=email.trim().toLowerCase(java.util.Locale.ROOT);e.department=department;e.designation=designation;return employees.save(e);}
 @Transactional public Employee update(Long id,String name,String department,String designation,boolean active){Employee e=employees.lock(id).orElseThrow(WorkforceService::missing);e.name=name;e.department=department;e.designation=designation;e.active=active;return e;}
 @Transactional public LeaveRequest apply(Long id,LocalDate start,LocalDate end,String reason){
 Employee e=employees.lock(id).orElseThrow(WorkforceService::missing);if(!e.active)throw bad("Inactive employee");
 if(start.isBefore(LocalDate.now())||end.isBefore(start))throw bad("Invalid date range");
 if(days(start,end)>e.leaveBalance)throw bad("Insufficient leave balance");
 for(LeaveRequest l:leaves.findByEmployeeId(id))if(l.status!=LeaveRequest.Status.REJECTED&&!end.isBefore(l.startDate)&&!start.isAfter(l.endDate))throw bad("Overlapping leave request");
 LeaveRequest l=new LeaveRequest();l.employeeId=id;l.startDate=start;l.endDate=end;l.reason=reason;return leaves.save(l);}
 @Transactional public LeaveRequest decide(Long id,LeaveRequest.Status status){
 if(status==LeaveRequest.Status.PENDING)throw bad("Choose approved or rejected");
 Long owner=leaves.owner(id).orElseThrow(WorkforceService::missing);
 Employee e=employees.lock(owner).orElseThrow(WorkforceService::missing);
 LeaveRequest l=leaves.lock(id).orElseThrow(WorkforceService::missing);
 if(l.status!=LeaveRequest.Status.PENDING)throw bad("Already decided");
 if(status==LeaveRequest.Status.APPROVED){long n=days(l.startDate,l.endDate);if(!e.active||n>e.leaveBalance)throw bad("Inactive employee or insufficient balance");e.leaveBalance-= (int)n;}
 l.status=status;return l;}
 static long days(LocalDate a,LocalDate b){return ChronoUnit.DAYS.between(a,b)+1;}
}
