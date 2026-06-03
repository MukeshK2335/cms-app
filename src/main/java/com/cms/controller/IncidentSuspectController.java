package com.cms.controller;

import com.cms.dto.IncidentSuspectReqSto;
import com.cms.dto.IncidentSuspectRespDto;
import com.cms.dto.SuspectWithStationRespDto;
import com.cms.service.IncidentSuspectService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/incident/suspect")
@AllArgsConstructor
public class IncidentSuspectController {

    private final IncidentSuspectService incidentSuspectService;
    /*
     * Req:
     * suspect should be present in db (suspectId)
     * incident should be present in db (incidentId)
     * */
    @PostMapping("/add/{incidentId}/{suspectId}")
    public void add(@PathVariable int incidentId ,
                    @PathVariable int suspectId,
                    @Valid  @RequestBody IncidentSuspectReqSto dto){
        incidentSuspectService.add(incidentId,suspectId,dto);
    }

    @GetMapping("/by-incident/{incidentId}")
    public List<IncidentSuspectRespDto> getAllSuspectByIncident(@PathVariable int incidentId){
        return incidentSuspectService.getAllSuspectByIncident(incidentId);
    }
    // this is the version 2 where i fetched incidentsuspect table and got all the required table
    @GetMapping("/v2/by-incident/{incidentId}")
    public List<IncidentSuspectRespDto> getAllSuspectByIncidentv2(@PathVariable int incidentId){
        return incidentSuspectService.getAllSuspectByIncidentv2(incidentId);
    }

    @GetMapping("/by-station/{stationId}")
    public List<SuspectWithStationRespDto> getAllSuspectByStation(@PathVariable int stationId){
        return incidentSuspectService.getAllSuspectByStation(stationId);
    }
}