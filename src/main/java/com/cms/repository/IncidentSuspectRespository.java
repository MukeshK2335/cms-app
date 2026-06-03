package com.cms.repository;

import com.cms.model.IncidentSuspect;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface IncidentSuspectRespository extends JpaRepository<IncidentSuspect,Integer> {


    //Write a query to fetch IncidentSuspect with station ID
    @Query("""
               select is from IncidentSuspect is
               join is.incident i
               join i.officer o
               join o.station s
               where s.id=?1
                 """)
    List<IncidentSuspect> findSuspectByStation(int stationId);

    @Query("""
                select is from IncidentSuspect is
                join is.incident i
                where i.id=?1
                """)
    List<IncidentSuspect> findAllSuspectByIncident(int incidentId);
}
