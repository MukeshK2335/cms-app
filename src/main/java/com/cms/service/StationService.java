package com.cms.service;

import com.cms.dto.OfficerResponseDto;
import com.cms.dto.StationResponseDto;
import com.cms.mapper.StationMapper;
import com.cms.model.Incident;
import com.cms.model.Officer;
import com.cms.model.Station;
import com.cms.repository.StationRespository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@AllArgsConstructor
public class StationService {
    private StationRespository stationRespository;
    private IncidentService incidentService;
    private OfficerService officerService;
    public StationResponseDto  getStationByIncidentId(int incidentId) {
       Incident incident=incidentService.getById(incidentId);
       Officer officer=officerService.getByIncidentId(incidentId);
       Station station=stationRespository.getStationByIncidentId(incidentId);

       return StationMapper.entityToDto(station,officer);
    }
}
