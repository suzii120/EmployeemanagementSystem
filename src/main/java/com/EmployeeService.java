import java.util.Optional;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
  
  private final EmployeeRepository employeeRepository;

public EmployeeService(EmployeeRepository employeeRepository) {
    this.employeeRepository = employeeRepository;
}
    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
}
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public Optional<Employee> getEmployeeById(Integer id) {
        return employeeRepository.findById(id);
    }
    public void deleteEmployee(Integer id) {
        employeeRepository.deleteById(id);
    }
    public Employee updateEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }
}
