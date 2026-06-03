package com.cms.controller;

import com.cms.dto.IncidentDto;
import com.cms.dto.IncidentOfficerDto;
import com.cms.dto.IncidentRespDto;
import com.cms.dto.IncidentTypeIncidentCountDto;
import com.cms.enums.IncidentType;
import com.cms.exception.ResourceNotFoundException;
import com.cms.model.Incident;
import com.cms.service.IncidentService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/*
 * In controller if you are creating REST APIs
 * then add
 * @RestController annotation which is a combo of
 * @Controller & @ResponseBody
 * But if you are using this controller to load java UI(jsp or Thymeleaf)
 * then use only @Controller
 * */
@RestController
@AllArgsConstructor

public class IncidentController {

    private final IncidentService incidentService;

    @GetMapping("/api/incident/all")
    public List<Incident> getAll( ){
        return incidentService.getAll( );
    }

    @GetMapping("/api/incident/all/v2")
    public IncidentRespDto getAllV2(@RequestParam int page,
                                    @RequestParam int size){
        return incidentService.getAllWithPagination( page,size);
    }

    @PostMapping("/api/incident/add")
    public void addIncident(@Valid @RequestBody IncidentDto dto){
        incidentService.addIncident(dto);
    }

    @PostMapping("/api/incident/add/v2/{officerId}")
    public void addIncidentWithOfficer(@Valid @RequestBody IncidentDto dto,
                                       @PathVariable int officerId){
        incidentService.addIncidentWithOfficer(dto,officerId);
    }

    @GetMapping("/api/incident/get-one/{id}")
    public ResponseEntity<Incident> getById(@PathVariable int id){ //<-- path variable
        return ResponseEntity
                .ok(incidentService.getById(id));
    }

    @DeleteMapping("/api/incident/delete/{id}")
    public void deleteById(@PathVariable int id){
        incidentService.deleteById(id);
    }

    @PutMapping("/api/incident/update/{id}")
    public void update(@PathVariable int id,
                       @RequestBody Incident updatedIncident){
        incidentService.update(id, updatedIncident);
    }

    @GetMapping("/api/incident/type")
    public List<Incident> getByIncidentType(@RequestParam IncidentType incidentType){
        return incidentService.getByIncidentType(incidentType);
    }

    @GetMapping("/api/incident/v2/getOfficerId/{id}")
    public List<IncidentOfficerDto> getIncidentByOfficerId(@PathVariable int id){
        return incidentService.getIncidentByOfficerId(id);
    }


    @GetMapping("/api/incident/get/officer")
    public List<IncidentOfficerDto> getIncidentByOfficerUseername(@RequestParam String userName){
        return incidentService.getIncidentByOfficerUseername(userName);
    }

    @GetMapping("/api/incident/getBy-status/stat")
    public IncidentTypeIncidentCountDto getByStatus(){
        return incidentService.getByStatus();
    }

}