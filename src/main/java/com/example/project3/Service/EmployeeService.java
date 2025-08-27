package com.example.project3.Service;

import com.example.project3.Api.ApiException;
import com.example.project3.DTO.EmployeeDTOIn;
import com.example.project3.DTO.EmployeeDTOOut;
import com.example.project3.Model.Employee;
import com.example.project3.Model.User;
import com.example.project3.Repository.EmployeeRepository;
import com.example.project3.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final UserRepository userRepository;

    // 1. Register Employee (assign user as employee)
    public void register(EmployeeDTOIn dto) {
        User user = userRepository.findUserById(dto.getUserId());

        if (user == null) {
            throw new ApiException("User not found");
        }

        if (!user.getRole().equals("EMPLOYEE")) {
            throw new ApiException("User must have EMPLOYEE role");
        }

        if (user.getEmployee() != null) {
            throw new ApiException("This user is already registered as Employee");
        }

        Employee employee = new Employee();
        employee.setUser(user);
        employee.setPosition(dto.getPosition());
        employee.setSalary(dto.getSalary());

        employeeRepository.save(employee);

        user.setEmployee(employee);
        userRepository.save(user);
    }

    // 2. Get all employees
    public List<EmployeeDTOOut> getAll() {
        return employeeRepository.findAll().stream()
                .map(e -> new EmployeeDTOOut(
                        e.getId(),
                        e.getUser().getUsername(),
                        e.getPosition(),
                        e.getSalary()
                ))
                .collect(Collectors.toList());
    }

    // 3. Get employee by id
    public EmployeeDTOOut getById(Integer id) {
        Employee employee = employeeRepository.findEmployeeById(id);

        if (employee == null) {
            throw new ApiException("Employee not found");
        }

        return new EmployeeDTOOut(
                employee.getId(),
                employee.getUser().getUsername(),
                employee.getPosition(),
                employee.getSalary()
        );
    }

    // 4. Delete employee
    public void delete(Integer id) {
        Employee employee = employeeRepository.findEmployeeById(id);

        if (employee == null) {
            throw new ApiException("Employee not found");
        }

        employeeRepository.delete(employee);
    }
}
