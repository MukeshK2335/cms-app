package com.cms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record EmployeeProjectRespDto(
        @NotBlank
        @NotNull
        @Size(max = 100)
        String roleDetail,
        @NotNull
        @NotBlank
        @Size(max = 100)
        String duration
) {

}
