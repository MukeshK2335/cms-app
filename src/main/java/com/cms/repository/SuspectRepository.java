package com.cms.repository;

import com.cms.model.Suspect;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface SuspectRepository extends JpaRepository<Suspect,Integer> {


    @Query("""
               select s from IncidentSuspect is
               join is.suspect s
               join is.incident i
               where i.id=?1
               """)
    List<Suspect> findByAllSuspectByIncident(int incidentId);


}
