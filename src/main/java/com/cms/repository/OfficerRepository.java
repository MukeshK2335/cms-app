package com.cms.repository;

import com.cms.dto.IncidentOfficerStatJpqlDto;
import com.cms.dto.OfficerResponseDto;
import com.cms.model.Officer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OfficerRepository extends JpaRepository<Officer,Integer> {
    Officer findByUserUsername(String userName);


    @Query("""
                 select o from Officer o where o.station.stationHead.user.username=?1
                 """)
    List<Officer> findOfficerByStationHead(String stationHeadUsername);

    @Query("""
                select o from Incident i join i.officer o
                where i.id=?1
                """)
    Officer getByIncidentId(int incidentId);

    @Query("""
              select new com.cms.dto.IncidentOfficerStatJpqlDto(i.officer.name, count(i.id))
              from Incident i
              group by i.officer.id
              """)
    List<IncidentOfficerStatJpqlDto> incidentByOfficerStat();
}