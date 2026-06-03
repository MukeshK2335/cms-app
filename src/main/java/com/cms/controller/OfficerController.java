package com.cms.controller;

import com.cms.dto.OfficerIncidentRespDto;
import com.cms.dto.OfficerReqDto;
import com.cms.dto.OfficerResponseDto;
import com.cms.repository.OfficerRepository;
import com.cms.service.OfficerService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.security.Principal;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/officer")
public class OfficerController {
    private OfficerService officerService;
    @GetMapping("/by-station-head")
    public List<OfficerResponseDto> getOfficersByHead(@RequestParam String stationHeadUsername){
        return officerService.getOfficersByHead(stationHeadUsername);
    }

    @PostMapping("/add")
    public void postOfficer(@Valid @RequestBody OfficerReqDto dto){
         officerService.add(dto);
    }

    @GetMapping("/by-incident/stat")
    public OfficerIncidentRespDto incidentByOfficerStat(){
        return officerService.incidentByOfficerStat();
    }

    @PostMapping("/id/upload")
    public void upload(Principal principal, @RequestParam("file")MultipartFile file) throws IOException {
        String userName= principal.getName();
        officerService.upload(userName,file);
    }
}
