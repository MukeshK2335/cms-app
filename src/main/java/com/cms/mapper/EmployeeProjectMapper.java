package com.cms.mapper;

import com.cms.dto.EmployeeProjectRespDto;
import com.cms.dto.IncidentSuspectReqSto;
import com.cms.model.EmployeeProject;
import com.cms.model.IncidentSuspect;
import org.springframework.stereotype.Component;

@Component
public class EmployeeProjectMapper {

    public EmployeeProject mapDtoToEntity(EmployeeProjectRespDto dto){
       EmployeeProject employeeProject=new EmployeeProject();
       employeeProject.setRoleDetails(dto.roleDetail());
       employeeProject.setDuration(dto.duration());
       return employeeProject;
    }
}
