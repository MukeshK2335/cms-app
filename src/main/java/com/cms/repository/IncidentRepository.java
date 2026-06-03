package com.cms.repository;

import com.cms.dto.IncidentTypeCountJpqlDto;
import com.cms.dto.IncidentTypeIncidentCountDto;
import com.cms.enums.IncidentType;
import com.cms.model.Incident;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IncidentRepository extends JpaRepository<Incident, Integer> {

    List<Incident> findByIncidentType(IncidentType type);
    List<Incident> findByOfficerId(int officerId);

    List<Incident> findByOfficerUserUsername(String userName);

    @Query("""
                select i.incidentType as type,count(i.id) as numberOfIncident  from Incident i
                group by i.incidentType
                """)
    List<IncidentTypeCountJpqlDto> getByStatus();
}