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
public class SPM {
    @JsonProperty("Set ID")
    private String setID;

    @JsonProperty("Specimen ID")
    private String specimenID;

    @JsonProperty("Specimen Type")
    private String specimenType;

    @JsonProperty("Specimen Collection Method")
    private String specimenCollectionMethod;

    @JsonProperty("Specimen Source Site")
    private String specimenSourceSite;

    @JsonProperty("Specimen Role")
    private String specimenRole;

    @JsonProperty("Specimen Collection Date/Time")
    private String specimenCollectionDateTime;

    @JsonProperty("Specimen Condition")
    private String specimenCondition;
    // Getters and Setters
}
