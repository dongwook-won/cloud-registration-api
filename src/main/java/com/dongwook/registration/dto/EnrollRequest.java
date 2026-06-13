package com.dongwook.registration.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EnrollRequest {

    @NotNull
    private Long studentId;
}
