import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {
  private final EmployeeService employeeService;

public EmployeeController(EmployeeService employeeService) {
    this.employeeService = employeeService;
}
@PostMapping("/employees")
public Employee addEmployee(@RequestBody Employee employee) {
    return employeeService.saveEmployee(employee);
}
  @GetMapping("/employees")
public List<Employee> getAllEmployees() {
    return employeeService.getAllEmployees();
}
  @GetMapping("/employees/{id}")
public Employee getEmployeeById(@PathVariable Integer id) {
    return employeeService.getEmployeeById(id)
            .orElseThrow(() -> new RuntimeException("Employee not found"));
}
  @DeleteMapping("/employees/{id}")
public void deleteEmployee(@PathVariable Integer id) {
    employeeService.deleteEmployee(id);
}
  @PutMapping("/employees/{id}")
public Employee updateEmployee(
        @PathVariable Integer id,
        @RequestBody Employee employee) {

    employee.setId(id);
    return employeeService.updateEmployee(employee);
}
