package com.cms.dto;

import java.util.List;

public record OfficerIncidentRespDto(
        String title,
        List<String> label,
        List<Long> data
) {
}
