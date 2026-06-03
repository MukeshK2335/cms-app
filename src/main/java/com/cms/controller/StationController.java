package com.cms.controller;

import com.cms.dto.StationResponseDto;
import com.cms.service.StationService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/station")
@AllArgsConstructor
public class StationController {
    private StationService stationService;
    @GetMapping("/by-incident/{incidentId}")
    public StationResponseDto getStationByIncidentId(@PathVariable int incidentId){
        return stationService.getStationByIncidentId(incidentId);

    }

}
