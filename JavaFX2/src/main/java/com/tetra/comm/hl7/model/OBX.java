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
public  class OBX {
    @JsonProperty("References Range")
    private String referencesRange;

    @JsonProperty("Observation Result Status")
    private String observationResultStatus;

    @JsonProperty("Date/Time of Observation")
    private String dateTimeOfObservation;

    @JsonProperty("Observation Identifier")
    private String observationIdentifier;

    @JsonProperty("Observation Value")
    private String observationValue;

    @JsonProperty("Units")
    private String units;

    @JsonProperty("abnormalFlags")
    private String abnormalFlags;

    @JsonProperty("Observation Method")
    private String observationMethod;

    @JsonProperty("Set ID")
    private String setId;
}
