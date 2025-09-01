package com.tetra.comm.base.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PID {
	@JsonProperty("Set ID")
    private String setID;

    @JsonProperty("Patient ID")
    private String patientID;

    @JsonProperty("Patient Identifier List")
    private String patientIdentifierList;

    @JsonProperty("Alternate Patient ID")
    private String alternatePatientID;

    @JsonProperty("Patient Name")
    private String patientName;

}
