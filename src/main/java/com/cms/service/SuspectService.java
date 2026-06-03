package com.cms.service;

import com.cms.exception.ResourceNotFoundException;
import com.cms.model.Incident;
import com.cms.model.IncidentSuspect;
import com.cms.model.Suspect;
import com.cms.repository.SuspectRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class SuspectService {
    private final SuspectRepository suspectRepository;
    public Suspect getById(int id) {
        return suspectRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Invalid incident id"));
    }

    public List<Suspect> getAllSuspectByIncident(int incidentId) {
        return suspectRepository.findByAllSuspectByIncident(incidentId);
    }


}
