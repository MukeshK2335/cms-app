package com.cms.service;

import com.cms.dto.IncidentOfficerStatJpqlDto;
import com.cms.dto.OfficerIncidentRespDto;
import com.cms.dto.OfficerReqDto;
import com.cms.dto.OfficerResponseDto;
import com.cms.enums.Role;
import com.cms.exception.ResourceNotFoundException;
import com.cms.mapper.OfficerMapper;
import com.cms.model.Incident;
import com.cms.model.Officer;
import com.cms.model.User;
import com.cms.repository.OfficerRepository;
import com.cms.utility.FileUtility;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

@Service
@AllArgsConstructor
public class OfficerService {

    private final OfficerRepository officerRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserService userService;
    private static final String UPLOAD_URL="C:/myTraining/uploads";

    public Officer getById(int officerId) {
        return officerRepository.findById(officerId)
                .orElseThrow(()-> new ResourceNotFoundException("Invalid Officer ID"));
    }

    public Officer getByUsername(String userName) {
        Officer officer=officerRepository.findByUserUsername(userName);
        if(officer==null){
            throw new ResourceNotFoundException("Invalid Username");
        }
        return officer;
    }

    public List<OfficerResponseDto>  getOfficersByHead(String stationHeadUsername) {
        List<Officer> list=officerRepository.findOfficerByStationHead(stationHeadUsername);
        return list.stream().map(OfficerMapper::entityToDto).toList();

    }

    public Officer getByIncidentId(int incidentId) {
        return officerRepository.getByIncidentId(incidentId);
    }

    public void add(OfficerReqDto dto) {
        User user=new User();
        user.setUsername(dto.username());
        user.setRole(Role.OFFICER);
        String encodedPassword=passwordEncoder.encode(dto.password());
        user.setPassword(encodedPassword);
        user=userService.save(user);
        Officer officer=new Officer();
        officer.setName(dto.name());
        officer.setUser(user);
        officerRepository.save(officer);
    }

    public OfficerIncidentRespDto incidentByOfficerStat() {

        List<IncidentOfficerStatJpqlDto> list=officerRepository.incidentByOfficerStat();

        List<String> label=list.stream().map(IncidentOfficerStatJpqlDto::name).toList();
        List<Long> data=list.stream().map(IncidentOfficerStatJpqlDto::numberOfIncident).toList();

        return new OfficerIncidentRespDto(
                "Incidents of the individual officer",
                label,
                data
        );
    }

    public void upload(String userName, MultipartFile file) throws IOException {

        Officer officer=officerRepository.findByUserUsername(userName);

        FileUtility.validFile(file);

        String fileName=file.getOriginalFilename();

        Path uploadPath= Paths.get(UPLOAD_URL);

        Path destinationPath=uploadPath.resolve(fileName);

        Files.copy(file.getInputStream(),destinationPath, StandardCopyOption.REPLACE_EXISTING);

        officer.setIdPath(fileName);
        officerRepository.save(officer);

    }
}