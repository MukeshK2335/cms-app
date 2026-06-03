package com.cms.dto;

import com.cms.enums.IncidentType;

import java.util.List;

public record IncidentTypeIncidentCountDto(
        String title,
        List<String> label,
        List<Long> data

) {
}
