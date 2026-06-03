package com.cms.dto;

import com.cms.enums.IncidentType;

public record IncidentTypeCountJpqlDto(
        IncidentType type,
        Long numberOfIncident
) {
}
