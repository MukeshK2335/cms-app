package com.cms.mapper;

import com.cms.dto.OfficerResponseDto;
import com.cms.dto.StationResponseDto;
import com.cms.model.Officer;
import com.cms.model.Station;

public class StationMapper {

    public static StationResponseDto entityToDto(Station station, Officer officer) {
        return new StationResponseDto(
                station.getId(),
                station.getStationTitle(),
                station.getStationHead().getName(),
                officer.getName()
        );
    }
}
