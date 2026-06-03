package com.cms.mapper;

import com.cms.dto.IncidentDto;
import com.cms.dto.IncidentSuspectReqSto;
import com.cms.dto.IncidentSuspectRespDto;
import com.cms.dto.SuspectWithStationRespDto;
import com.cms.model.Incident;
import com.cms.model.IncidentSuspect;
import com.cms.model.Suspect;
import jakarta.persistence.Column;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class IncidentSuspectMapper {

    public IncidentSuspect mapDtoToEntity(IncidentSuspectReqSto dto){
        IncidentSuspect incidentSuspect=new IncidentSuspect();
        incidentSuspect.setDetails(dto.detail());
        return incidentSuspect;
    }

    public IncidentSuspectRespDto entity2dto(Suspect suspect, Incident incident){
        return new IncidentSuspectRespDto(
        incident.getIncidentType(),
        incident.getIncidentStatus(),
        incident.getProgressDetails(),
        suspect.getName(),
        suspect.getContact(),
        suspect.getId());

    }
    public SuspectWithStationRespDto entitytoDto(IncidentSuspect dto){
        return new SuspectWithStationRespDto(
              dto.getSuspect().getName(),
                dto.getSuspect().getContact(),
                dto.getSuspect().getCity(),
                dto.getIncident().getIncidentType(),
                dto.getIncident().getIncidentStatus(),
                dto.getIncident().getOfficer().getName(),
                dto.getIncident().getOfficer().getStation().getStationTitle()
        );
    }

    public IncidentSuspectRespDto entity2dto(IncidentSuspect is){
        return new IncidentSuspectRespDto(
                is.getIncident().getIncidentType(),
                is.getIncident().getIncidentStatus(),
                is.getIncident().getProgressDetails(),
                is.getSuspect().getName(),
                is.getSuspect().getContact(),
                is.getSuspect().getId());


    }


}
