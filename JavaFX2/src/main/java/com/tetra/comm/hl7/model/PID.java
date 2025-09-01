package com.tetra.comm.hl7.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PID {
    @JsonProperty("patientName")
    private String patientName;

    @JsonProperty("patientSex")
    private String patientSex;

    @JsonProperty("patientId")
    private String patientId;

    @JsonProperty("patientBirthDate")
    private String patientBirthDate;
}