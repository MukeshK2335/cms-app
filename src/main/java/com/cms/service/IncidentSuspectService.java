package com.cms.service;

import com.cms.dto.IncidentSuspectReqSto;
import com.cms.dto.IncidentSuspectRespDto;
import com.cms.dto.SuspectWithStationRespDto;
import com.cms.exception.ResourceNotFoundException;
import com.cms.mapper.IncidentSuspectMapper;
import com.cms.model.Incident;
import com.cms.model.IncidentSuspect;
import com.cms.model.Suspect;
import com.cms.repository.IncidentRepository;
import com.cms.repository.IncidentSuspectRespository;
import com.cms.repository.SuspectRepository;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class IncidentSuspectService {
  private final IncidentService incidentService;
  private final SuspectService suspectService;
  private final IncidentSuspectMapper incidentSuspectMapper;
  private final IncidentSuspectRespository incidentSuspectRespository;

    public void add(int incidentId, int suspectId, @Valid IncidentSuspectReqSto dto) {
        Incident incident= incidentService.getById(incidentId);
        Suspect suspect= suspectService.getById(suspectId);
        IncidentSuspect incidentSuspect=incidentSuspectMapper.mapDtoToEntity(dto);
        incidentSuspect.setIncident(incident);
        incidentSuspect.setSuspect(suspect);
        incidentSuspectRespository.save(incidentSuspect);

    }

    public List<IncidentSuspectRespDto> getAllSuspectByIncident(int incidentId) {
        Incident incident= incidentService.getById(incidentId);
        List<Suspect> suspects=suspectService.getAllSuspectByIncident(incidentId);
        //Issuse here i can map directly so i used lamba expression to map both Suspect ans Incident
        return suspects.stream().map((suspect -> incidentSuspectMapper.entity2dto(suspect,incident))).toList();
    }

    public List<SuspectWithStationRespDto> getAllSuspectByStation(int stationId) {
        // Write the JPQL to fetch the IncidentSuspect
        List<IncidentSuspect> incidentSuspects=incidentSuspectRespository.findSuspectByStation(stationId);
        return incidentSuspects.stream().map(s->incidentSuspectMapper.entitytoDto(s)).toList();

    }

    // this is version 2 of gettign suspect by incident
    public List<IncidentSuspectRespDto> getAllSuspectByIncidentv2(int incidentId) {
        List<IncidentSuspect> suspects=incidentSuspectRespository.findAllSuspectByIncident(incidentId);
        return suspects.stream().map((is->incidentSuspectMapper.entity2dto(is))).toList();
    }
}
