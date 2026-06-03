package com.cms.service;

import com.cms.exception.ResourceNotFoundException;
import com.cms.model.Employee;
import com.cms.repository.EmployeeRepository;
import com.cms.repository.ProjectRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    public Employee getById(int employeeId) {
        return employeeRepository.findById(employeeId).orElseThrow(()->new ResourceNotFoundException("Invalid Employee ID"));

    }
}
