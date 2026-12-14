package com.staff360;
import org.springframework.web.bind.annotation.*; import org.springframework.http.*; import org.springframework.web.server.ResponseStatusException; import jakarta.validation.Valid; import jakarta.validation.constraints.*; import java.time.LocalDate; import java.util.*;
@RestController @RequestMapping("/api") public class WorkforceController {
 private final WorkforceService service;private final EmployeeRepository employees;private final LeaveRepository leaves;
 public WorkforceController(WorkforceService service,EmployeeRepository employees,LeaveRepository leaves){this.service=service;this.employees=employees;this.leaves=leaves;}
 record NewEmployee(@NotBlank String name,@NotBlank @Email String email,@NotBlank String department,@NotBlank String designation){}
 record UpdateEmployee(@NotBlank String name,@NotBlank String department,@NotBlank String designation,boolean active){}
 record NewLeave(@NotNull Long employeeId,@NotNull LocalDate startDate,@NotNull LocalDate endDate,@NotBlank String reason){}
 record Decision(@NotNull LeaveRequest.Status status){}
 @GetMapping("/employees") public List<Employee> employees(){return employees.findAll();}
 @PostMapping("/employees") @ResponseStatus(HttpStatus.CREATED) public Employee create(@Valid @RequestBody NewEmployee r){return service.create(r.name(),r.email(),r.department(),r.designation());}
 @PutMapping("/employees/{id}") public Employee update(@PathVariable Long id,@Valid @RequestBody UpdateEmployee r){return service.update(id,r.name(),r.department(),r.designation(),r.active());}
 @GetMapping("/leaves") public List<LeaveRequest> leaves(){return leaves.findAll();}
 @PostMapping("/leaves") @ResponseStatus(HttpStatus.CREATED) public LeaveRequest apply(@Valid @RequestBody NewLeave r){return service.apply(r.employeeId(),r.startDate(),r.endDate(),r.reason());}
 @PatchMapping("/leaves/{id}") public LeaveRequest decide(@PathVariable Long id,@Valid @RequestBody Decision r){return service.decide(id,r.status());}
 @ExceptionHandler(ResponseStatusException.class) public ResponseEntity<Map<String,String>> error(ResponseStatusException e){return ResponseEntity.status(e.getStatusCode()).body(Map.of("message",e.getReason()==null?"Request failed":e.getReason()));}
 @ExceptionHandler(org.springframework.dao.DataIntegrityViolationException.class) public ResponseEntity<Map<String,String>> conflict(){return ResponseEntity.status(409).body(Map.of("message","Duplicate or conflicting record"));}
}
