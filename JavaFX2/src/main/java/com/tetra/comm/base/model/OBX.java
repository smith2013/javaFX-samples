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
public class OBX {
	@JsonProperty("Set ID")
    private String setID;

    @JsonProperty("Observation Identifier")
    private String observationIdentifier;

    @JsonProperty("Observation Value")
    private String observationValue;

    @JsonProperty("Units")
    private String units;

    @JsonProperty("References Range")
    private String referencesRange;

    @JsonProperty("Observation Result Status")
    private String observationResultStatus;

    @JsonProperty("Date/Time of Observation")
    private String dateTimeOfObservation;

    @JsonProperty("Observation Method")
    private String observationMethod;
}
