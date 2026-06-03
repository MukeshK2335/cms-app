package com.cms.service;

import com.cms.dto.EmployeeProjectRespDto;
import com.cms.mapper.EmployeeProjectMapper;
import com.cms.model.Employee;
import com.cms.model.EmployeeProject;
import com.cms.model.Project;
import com.cms.repository.EmployeeProjectRepository;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class EmployeeProjectService {
    private final EmployeeService employeeService;
    private final ProjectService projectService;
    private final EmployeeProjectMapper employeeProjectMapper;
    private final EmployeeProjectRepository employeeProjectRepository;
    public void add(int employeeId, int projectId, @Valid EmployeeProjectRespDto dto) {
        Employee employee=employeeService.getById(employeeId);
        Project project=projectService.getById(projectId);
        EmployeeProject employeeProject=employeeProjectMapper.mapDtoToEntity(dto);
        employeeProject.setEmployee(employee);
        employeeProject.setProject(project);
        employeeProjectRepository.save(employeeProject);

    }
}
